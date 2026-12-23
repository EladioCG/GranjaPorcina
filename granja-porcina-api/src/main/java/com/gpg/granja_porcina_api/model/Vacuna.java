package com.gpg.granja_porcina_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "vacunas")
public class Vacuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vacuna")
    private Long idVacuna;

    @Column(name = "nombre_vacuna", nullable = false, unique = true, length = 100)
    private String nombreVacuna;

    @Column(name = "descripcion", length = 255)
    private String descripcion;
}
