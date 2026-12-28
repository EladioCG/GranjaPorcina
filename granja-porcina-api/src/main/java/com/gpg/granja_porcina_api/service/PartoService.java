package com.gpg.granja_porcina_api.service;

import com.gpg.granja_porcina_api.dto.IniciarMontaDTO;
import com.gpg.granja_porcina_api.dto.RegistrarPartoDTO;
import com.gpg.granja_porcina_api.model.*;
import com.gpg.granja_porcina_api.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PartoService {

    private final PartoRepository partoRepository;
    private final CerdoRepository cerdoRepository;
    private final RazaRepository razaRepository;
    private final ProtocoloVacunacionRepository protocoloRepository;
    private final HistorialVacunaRepository historialVacunaRepository;

    public List<Parto> listarTodos() {
        return partoRepository.findAll();
    }

    public List<Parto> listarEnGestacion() {
        return partoRepository.findByEstadoPartoOrderByFechaMontaAsc(EstadoParto.GESTACION);
    }

    // 1. INICIAR MONTA: Guarda el proceso y agenda automáticamente las vacunas de gestación (85 y 95 días)
    @Transactional
    public Parto iniciarMonta(IniciarMontaDTO dto) {
        Cerdo cerda = cerdoRepository.findById(dto.getIdCerda())
                .orElseThrow(() -> new RuntimeException("Cerda no encontrada"));

        if (cerda.getGenero() != Genero.HEMBRA) {
            throw new RuntimeException("Solo se puede iniciar un proceso de monta con una cerda HEMBRA.");
        }

        Raza razaCrias = razaRepository.findById(dto.getIdRazaCrias())
                .orElseThrow(() -> new RuntimeException("Raza de las crías no encontrada"));

        Parto parto = new Parto();
        parto.setCerda(cerda);
        parto.setFechaMonta(dto.getFechaMonta());
        parto.setRazaCrias(razaCrias);
        parto.setEstadoParto(EstadoParto.GESTACION);

        Parto partoGuardado = partoRepository.save(parto);

        // Agendar vacunas automáticas para la madre durante la gestación (evento MONTA)
        List<ProtocoloVacunacion> protocolosGestacion = protocoloRepository
                .findByEventoDisparadorAndAplicaA(EventoDisparador.MONTA, AplicaA.CERDA_MADRE);

        for (ProtocoloVacunacion protocolo : protocolosGestacion) {
            agendarVacuna(cerda, protocolo, dto.getFechaMonta());
        }

        return partoGuardado;
    }

    // 2. DEFINIR PARTO: Calcula destete (+115 días), crea lechones sin arete y agenda solo las vacunas elegidas
    @Transactional
    public Parto registrarParto(Long idParto, RegistrarPartoDTO dto) {
        Parto parto = partoRepository.findById(idParto)
                .orElseThrow(() -> new RuntimeException("Registro de monta/parto no encontrado"));

        if (parto.getEstadoParto() != EstadoParto.GESTACION) {
            throw new RuntimeException("Este proceso ya fue registrado como parido anteriormente.");
        }

        int machos = dto.getCantidadMachos() != null ? dto.getCantidadMachos() : 0;
        int hembras = dto.getCantidadHembras() != null ? dto.getCantidadHembras() : 0;
        int totalParidos = machos + hembras;

        parto.setFechaParto(dto.getFechaParto());
        parto.setFechaDestete(dto.getFechaParto().plusDays(115)); // Regla de negocio: destete a los 115 días
        parto.setCantidadMachos(machos);
        parto.setCantidadHembras(hembras);
        parto.setCantidadParidos(totalParidos);
        parto.setEstadoParto(EstadoParto.PARIDO);

        Parto partoActualizado = partoRepository.save(parto);

        // Agendar vacunas post-parto de la madre (ej. Ery Parvo Lepto a los 10 días)
        List<ProtocoloVacunacion> protocolosMadrePostParto = protocoloRepository
                .findByEventoDisparadorAndAplicaA(EventoDisparador.PARTO, AplicaA.CERDA_MADRE);

        for (ProtocoloVacunacion protocolo : protocolosMadrePostParto) {
            agendarVacuna(parto.getCerda(), protocolo, dto.getFechaParto());
        }

        // Obtener únicamente los protocolos de vacunas que el usuario marcó en pantalla para las crías
        List<ProtocoloVacunacion> protocolosElegidos = (dto.getProtocolosSeleccionados() != null && !dto.getProtocolosSeleccionados().isEmpty())
                ? protocoloRepository.findAllById(dto.getProtocolosSeleccionados())
                : List.of();

        // Crear automáticamente los lechones MACHOS sin arete (estadoArete = PENDIENTE)
        for (int i = 0; i < machos; i++) {
            crearCriaConVacunas(partoActualizado, Genero.MACHO, protocolosElegidos);
        }

        // Crear automáticamente las lechonas HEMBRAS sin arete (estadoArete = PENDIENTE)
        for (int i = 0; i < hembras; i++) {
            crearCriaConVacunas(partoActualizado, Genero.HEMBRA, protocolosElegidos);
        }

        return partoActualizado;
    }

    // 3. MARCAR DESTETE COMPLETADO
    public Parto marcarDestetado(Long idParto) {
        Parto parto = partoRepository.findById(idParto)
                .orElseThrow(() -> new RuntimeException("Parto no encontrado"));
        parto.setEstadoParto(EstadoParto.DESTETADO);
        return partoRepository.save(parto);
    }

    // --- MÉTODOS AUXILIARES PRIVADOS ---
    private void crearCriaConVacunas(Parto parto, Genero genero, List<ProtocoloVacunacion> protocolosElegidos) {
        Cerdo cria = new Cerdo();
        cria.setCodigoArete(null);
        cria.setEstadoArete(EstadoArete.PENDIENTE); // Dispara el recordatorio en el panel principal
        cria.setGenero(genero);
        cria.setFechaNacimiento(parto.getFechaParto());
        cria.setEstado(EstadoCerdo.ACTIVO);
        cria.setRaza(parto.getRazaCrias());
        cria.setPartoOrigen(parto);

        Cerdo criaGuardada = cerdoRepository.save(cria);

        // Agendar solo las vacunas seleccionadas por el usuario
        for (ProtocoloVacunacion protocolo : protocolosElegidos) {
            agendarVacuna(criaGuardada, protocolo, parto.getFechaParto());
        }
    }

    private void agendarVacuna(Cerdo cerdo, ProtocoloVacunacion protocolo, LocalDate fechaBase) {
        HistorialVacuna historial = new HistorialVacuna();
        historial.setCerdo(cerdo);
        historial.setProtocolo(protocolo);
        historial.setFechaProgramada(fechaBase.plusDays(protocolo.getDiasDespues()));
        historial.setEstado(EstadoVacuna.PENDIENTE);
        historialVacunaRepository.save(historial);
    }
}
