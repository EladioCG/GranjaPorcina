package com.gpg.granja_porcina_api.dto;

import com.gpg.granja_porcina_api.model.EstadoCerdo;
import com.gpg.granja_porcina_api.model.Genero;
import lombok.Data;
import java.time.LocalDate;

@Data
public class CerdoRequestDTO {
    private String codigoArete;
    private Genero genero;
    private LocalDate fechaNacimiento;
    private EstadoCerdo estado;
    private Long idRaza;
}
