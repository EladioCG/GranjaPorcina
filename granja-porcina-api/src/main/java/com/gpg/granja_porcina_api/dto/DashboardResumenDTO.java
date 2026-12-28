package com.gpg.granja_porcina_api.dto;

import com.gpg.granja_porcina_api.model.Cerdo;
import com.gpg.granja_porcina_api.model.HistorialVacuna;
import com.gpg.granja_porcina_api.model.Parto;
import lombok.Data;
import java.util.List;

@Data
public class DashboardResumenDTO {
    private List<HistorialVacuna> alertasVacunas;
    private List<Cerdo> cerdosSinArete;
    private List<Parto> proximosDestetes;
    private long totalCerdosActivos;
}
