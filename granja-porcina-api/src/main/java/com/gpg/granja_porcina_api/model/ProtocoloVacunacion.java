package com.gpg.granja_porcina_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "protocolos_vacunacion")
public class ProtocoloVacunacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_protocolo")
    private Long idProtocolo;

    @ManyToOne
    @JoinColumn(name = "id_vacuna", nullable = false)
    private Vacuna vacuna;

    @Enumerated(EnumType.STRING)
    @Column(name = "evento_disparador", nullable = false)
    private EventoDisparador eventoDisparador;

    @Column(name = "dias_despues", nullable = false)
    private Integer diasDespues;

    @Column(name = "numero_dosis", nullable = false)
    private Integer numeroDosis = 1;

    @Enumerated(EnumType.STRING)
    @Column(name = "aplica_a", nullable = false)
    private AplicaA aplicaA;

    @Column(name = "descripcion_regla", nullable = false, length = 200)
    private String descripcionRegla;
}
