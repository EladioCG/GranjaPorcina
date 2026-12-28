package com.gpg.granja_porcina_api.service;

import com.gpg.granja_porcina_api.dto.CerdoRequestDTO;
import com.gpg.granja_porcina_api.model.*;
import com.gpg.granja_porcina_api.repository.CerdoRepository;
import com.gpg.granja_porcina_api.repository.HistorialVacunaRepository;
import com.gpg.granja_porcina_api.repository.RazaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CerdoService {

    private final CerdoRepository cerdoRepository;
    private final RazaRepository razaRepository;
    private final HistorialVacunaRepository historialVacunaRepository;

    public List<Cerdo> listarTodos() {
        return cerdoRepository.findAll();
    }

    public List<Cerdo> listarCerdasMadresActivas() {
        return cerdoRepository.findByGeneroAndEstado(Genero.HEMBRA, EstadoCerdo.ACTIVO);
    }

    // Lista los recién nacidos sin arete para el recordatorio y la ventana de asignación
    public List<Cerdo> listarCerdosSinArete() {
        return cerdoRepository.findByEstadoAreteAndEstadoOrderByFechaNacimientoAsc(
                EstadoArete.PENDIENTE, EstadoCerdo.ACTIVO);
    }

    // Crear un cerdo manualmente (ej. reproductor comprado con arete)
    public Cerdo crearCerdoManual(CerdoRequestDTO dto) {
        if (dto.getCodigoArete() != null && !dto.getCodigoArete().isBlank()) {
            if (cerdoRepository.existsByCodigoArete(dto.getCodigoArete().trim())) {
                throw new RuntimeException("El código de arete ya está registrado en otro cerdo.");
            }
        }

        Raza raza = razaRepository.findById(dto.getIdRaza())
                .orElseThrow(() -> new RuntimeException("Raza no encontrada"));

        Cerdo cerdo = new Cerdo();
        cerdo.setGenero(dto.getGenero());
        cerdo.setFechaNacimiento(dto.getFechaNacimiento());
        cerdo.setRaza(raza);
        cerdo.setEstado(dto.getEstado() != null ? dto.getEstado() : EstadoCerdo.ACTIVO);

        if (dto.getCodigoArete() != null && !dto.getCodigoArete().isBlank()) {
            cerdo.setCodigoArete(dto.getCodigoArete().trim());
            cerdo.setEstadoArete(EstadoArete.ASIGNADO);
        } else {
            cerdo.setCodigoArete(null);
            cerdo.setEstadoArete(EstadoArete.PENDIENTE);
        }

        return cerdoRepository.save(cerdo);
    }

    // Asignar arete a un lechón recién nacido (quita el recordatorio automáticamente)
    public Cerdo asignarArete(Long idCerdo, String codigoArete) {
        if (codigoArete == null || codigoArete.isBlank()) {
            throw new RuntimeException("Debes ingresar un código de arete válido.");
        }
        String codigoLimpio = codigoArete.trim();
        if (cerdoRepository.existsByCodigoArete(codigoLimpio)) {
            throw new RuntimeException("El arete " + codigoLimpio + " ya pertenece a otro cerdo.");
        }

        Cerdo cerdo = cerdoRepository.findById(idCerdo)
                .orElseThrow(() -> new RuntimeException("Cerdo no encontrado"));

        cerdo.setCodigoArete(codigoLimpio);
        cerdo.setEstadoArete(EstadoArete.ASIGNADO);
        return cerdoRepository.save(cerdo);
    }

    public Cerdo actualizarCerdo(Long idCerdo, CerdoRequestDTO dto) {
        Cerdo cerdo = cerdoRepository.findById(idCerdo)
                .orElseThrow(() -> new RuntimeException("Cerdo no encontrado"));

        Raza raza = razaRepository.findById(dto.getIdRaza())
                .orElseThrow(() -> new RuntimeException("Raza no encontrada"));

        cerdo.setGenero(dto.getGenero());
        cerdo.setFechaNacimiento(dto.getFechaNacimiento());
        cerdo.setEstado(dto.getEstado());
        cerdo.setRaza(raza);

        if (dto.getCodigoArete() != null && !dto.getCodigoArete().isBlank()) {
            cerdo.setCodigoArete(dto.getCodigoArete().trim());
            cerdo.setEstadoArete(EstadoArete.ASIGNADO);
        }

        return cerdoRepository.save(cerdo);
    }

    public void eliminarCerdo(Long idCerdo) {
        cerdoRepository.deleteById(idCerdo);
    }

    public List<HistorialVacuna> obtenerHistorialVacunasPorCerdo(Long idCerdo) {
        return historialVacunaRepository.findByCerdoIdCerdoOrderByFechaProgramadaAsc(idCerdo);
    }
}
