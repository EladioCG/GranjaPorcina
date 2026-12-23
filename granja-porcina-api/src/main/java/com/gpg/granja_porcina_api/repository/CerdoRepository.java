package com.gpg.granja_porcina_api.repository;

import com.gpg.granja_porcina_api.model.Cerdo;
import com.gpg.granja_porcina_api.model.EstadoArete;
import com.gpg.granja_porcina_api.model.EstadoCerdo;
import com.gpg.granja_porcina_api.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CerdoRepository extends JpaRepository<Cerdo, Long> {

    // Recordatorio del panel principal y pantalla de asignación de aretes
    List<Cerdo> findByEstadoAreteAndEstadoOrderByFechaNacimientoAsc(EstadoArete estadoArete, EstadoCerdo estado);

    // Para listar solo cerdas madres activas al iniciar una monta
    List<Cerdo> findByGeneroAndEstado(Genero genero, EstadoCerdo estado);

    // Validar si un código de arete ya existe antes de asignarlo
    boolean existsByCodigoArete(String codigoArete);
}

