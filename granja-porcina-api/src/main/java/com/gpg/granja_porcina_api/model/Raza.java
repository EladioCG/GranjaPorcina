package com.gpg.granja_porcina_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "razas")
public class Raza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_raza")
    private Long idRaza;

    @Column(name = "nombre_raza", nullable = false, unique = true, length = 60)
    private String nombreRaza;
}
