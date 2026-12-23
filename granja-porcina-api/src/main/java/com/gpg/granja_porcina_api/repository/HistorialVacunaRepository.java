package com.gpg.granja_porcina_api.repository;

import com.gpg.granja_porcina_api.model.EstadoVacuna;
import com.gpg.granja_porcina_api.model.HistorialVacuna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface HistorialVacunaRepository extends JpaRepository<HistorialVacuna, Long> {

    // Alertas del Dashboard: vacunas PENDIENTES cuya fecha programada es hoy+5 días o anterior (incluye atrasadas)
    List<HistorialVacuna> findByEstadoAndFechaProgramadaLessThanEqualOrderByFechaProgramadaAsc(
            EstadoVacuna estado, LocalDate fechaLimite);

    // Hoja de vida de un cerdo específico: todas sus vacunas ordenadas por fecha
    List<HistorialVacuna> findByCerdoIdCerdoOrderByFechaProgramadaAsc(Long idCerdo);
}

