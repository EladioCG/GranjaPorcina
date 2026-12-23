package com.gpg.granja_porcina_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "cerdos")
public class Cerdo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cerdo")
    private Long idCerdo;

    @Column(name = "codigo_arete", unique = true, length = 30)
    private String codigoArete;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_arete", nullable = false)
    private EstadoArete estadoArete = EstadoArete.PENDIENTE;

    @Enumerated(EnumType.STRING)
    @Column(name = "genero", nullable = false)
    private Genero genero;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoCerdo estado = EstadoCerdo.ACTIVO;

    @ManyToOne
    @JoinColumn(name = "id_raza", nullable = false)
    private Raza raza;

    @ManyToOne
    @JoinColumn(name = "id_parto_origen")
    @JsonIgnoreProperties({"cerda"})
    private Parto partoOrigen;
}
