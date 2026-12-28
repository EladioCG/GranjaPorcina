package com.gpg.granja_porcina_api.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class IniciarMontaDTO {
    private Long idCerda;
    private LocalDate fechaMonta;
    private Long idRazaCrias;
}
