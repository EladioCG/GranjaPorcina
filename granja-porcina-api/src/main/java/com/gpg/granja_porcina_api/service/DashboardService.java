package com.gpg.granja_porcina_api.service;

import com.gpg.granja_porcina_api.dto.DashboardResumenDTO;
import com.gpg.granja_porcina_api.model.*;
import com.gpg.granja_porcina_api.repository.CerdoRepository;
import com.gpg.granja_porcina_api.repository.HistorialVacunaRepository;
import com.gpg.granja_porcina_api.repository.PartoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final HistorialVacunaRepository historialVacunaRepository;
    private final CerdoRepository cerdoRepository;
    private final PartoRepository partoRepository;

    public DashboardResumenDTO obtenerResumenPanelPrincipal() {
        DashboardResumenDTO resumen = new DashboardResumenDTO();

        // 1. Notificaciones de vacunas: desde hoy hasta +5 días (e incluye atrasadas que aún siguen PENDIENTES)
        LocalDate fechaLimite5Dias = LocalDate.now().plusDays(5);
        List<HistorialVacuna> alertas = historialVacunaRepository
                .findByEstadoAndFechaProgramadaLessThanEqualOrderByFechaProgramadaAsc(
                        EstadoVacuna.PENDIENTE, fechaLimite5Dias);
        resumen.setAlertasVacunas(alertas);

        // 2. Notificaciones de recién nacidos sin arete
        List<Cerdo> sinArete = cerdoRepository
                .findByEstadoAreteAndEstadoOrderByFechaNacimientoAsc(
                        EstadoArete.PENDIENTE, EstadoCerdo.ACTIVO);
        resumen.setCerdosSinArete(sinArete);

        // 3. Camadas pendientes de destete (115 días)
        List<Parto> destetes = partoRepository
                .findByEstadoPartoOrderByFechaDesteteAsc(EstadoParto.PARIDO);
        resumen.setProximosDestetes(destetes);

        // 4. Total de cerdos activos en la granja
        long activos = cerdoRepository.findAll().stream()
                .filter(c -> c.getEstado() == EstadoCerdo.ACTIVO)
                .count();
        resumen.setTotalCerdosActivos(activos);

        return resumen;
    }

    // Marcar una vacuna de la notificación como APLICADA (desaparece de la alerta)
    public HistorialVacuna marcarVacunaAplicada(Long idHistorial, String observaciones) {
        HistorialVacuna historial = historialVacunaRepository.findById(idHistorial)
                .orElseThrow(() -> new RuntimeException("Registro de vacuna no encontrado"));

        historial.setEstado(EstadoVacuna.APLICADA);
        historial.setFechaAplicacion(LocalDate.now());
        if (observaciones != null && !observaciones.isBlank()) {
            historial.setObservaciones(observaciones);
        }

        return historialVacunaRepository.save(historial);
    }
}
