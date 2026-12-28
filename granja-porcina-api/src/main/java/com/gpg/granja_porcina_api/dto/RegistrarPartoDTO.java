package com.gpg.granja_porcina_api.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class RegistrarPartoDTO {
    private LocalDate fechaParto;
    private Integer cantidadMachos;
    private Integer cantidadHembras;
    private List<Long> protocolosSeleccionados;
}
