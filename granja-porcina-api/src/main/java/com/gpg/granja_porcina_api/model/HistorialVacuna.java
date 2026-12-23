package com.gpg.granja_porcina_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "historial_vacunas")
public class HistorialVacuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial")
    private Long idHistorial;

    @ManyToOne
    @JoinColumn(name = "id_cerdo", nullable = false)
    private Cerdo cerdo;

    @ManyToOne
    @JoinColumn(name = "id_protocolo", nullable = false)
    private ProtocoloVacunacion protocolo;

    @Column(name = "fecha_programada", nullable = false)
    private LocalDate fechaProgramada;

    @Column(name = "fecha_aplicacion")
    private LocalDate fechaAplicacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoVacuna estado = EstadoVacuna.PENDIENTE;

    @Column(name = "observaciones", length = 255)
    private String observaciones;
}
