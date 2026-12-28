package com.gpg.granja_porcina_api.controller;

import com.gpg.granja_porcina_api.dto.DashboardResumenDTO;
import com.gpg.granja_porcina_api.model.HistorialVacuna;
import com.gpg.granja_porcina_api.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResumenDTO obtenerResumen() {
        return dashboardService.obtenerResumenPanelPrincipal();
    }

    @PatchMapping("/vacunas/{idHistorial}/aplicar")
    public HistorialVacuna aplicarVacuna(
            @PathVariable Long idHistorial,
            @RequestBody(required = false) Map<String, String> body) {
        String obs = (body != null) ? body.get("observaciones") : null;
        return dashboardService.marcarVacunaAplicada(idHistorial, obs);
    }
}
