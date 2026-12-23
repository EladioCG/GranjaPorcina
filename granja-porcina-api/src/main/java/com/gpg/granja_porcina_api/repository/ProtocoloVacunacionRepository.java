package com.gpg.granja_porcina_api.repository;

import com.gpg.granja_porcina_api.model.AplicaA;
import com.gpg.granja_porcina_api.model.EventoDisparador;
import com.gpg.granja_porcina_api.model.ProtocoloVacunacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProtocoloVacunacionRepository extends JpaRepository<ProtocoloVacunacion, Long> {

    // Busca protocolos según si son para LECHON o CERDA_MADRE (para los checkboxes en Angular)
    List<ProtocoloVacunacion> findByAplicaA(AplicaA aplicaA);

    // Busca protocolos según el evento que los dispara (MONTA, PARTO, NACIMIENTO) y a quién aplican
    List<ProtocoloVacunacion> findByEventoDisparadorAndAplicaA(EventoDisparador eventoDisparador, AplicaA aplicaA);
}

