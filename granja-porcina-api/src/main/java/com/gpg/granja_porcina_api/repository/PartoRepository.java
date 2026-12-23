package com.gpg.granja_porcina_api.repository;

import com.gpg.granja_porcina_api.model.EstadoParto;
import com.gpg.granja_porcina_api.model.Parto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PartoRepository extends JpaRepository<Parto, Long> {

    // Lista cerdas en GESTACION (para registrar parto) o PARIDO (para controlar destetes)
    List<Parto> findByEstadoPartoOrderByFechaMontaAsc(EstadoParto estadoParto);

    // Lista partos paridos ordenados por fecha de destete más próxima (para el dashboard)
    List<Parto> findByEstadoPartoOrderByFechaDesteteAsc(EstadoParto estadoParto);
}

