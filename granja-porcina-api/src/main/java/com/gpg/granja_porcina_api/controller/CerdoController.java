package com.gpg.granja_porcina_api.controller;

import com.gpg.granja_porcina_api.dto.CerdoRequestDTO;
import com.gpg.granja_porcina_api.model.Cerdo;
import com.gpg.granja_porcina_api.model.HistorialVacuna;
import com.gpg.granja_porcina_api.service.CerdoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cerdos")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class CerdoController {

    private final CerdoService cerdoService;

    @GetMapping
    public List<Cerdo> listarTodos() {
        return cerdoService.listarTodos();
    }

    @GetMapping("/madres")
    public List<Cerdo> listarCerdasMadres() {
        return cerdoService.listarCerdasMadresActivas();
    }

    @GetMapping("/sin-arete")
    public List<Cerdo> listarCerdosSinArete() {
        return cerdoService.listarCerdosSinArete();
    }

    @PostMapping
    public Cerdo crearCerdo(@RequestBody CerdoRequestDTO dto) {
        return cerdoService.crearCerdoManual(dto);
    }

    @PutMapping("/{id}")
    public Cerdo actualizarCerdo(@PathVariable Long id, @RequestBody CerdoRequestDTO dto) {
        return cerdoService.actualizarCerdo(id, dto);
    }

    @PatchMapping("/{id}/arete")
    public Cerdo asignarArete(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return cerdoService.asignarArete(id, body.get("codigoArete"));
    }

    @DeleteMapping("/{id}")
    public void eliminarCerdo(@PathVariable Long id) {
        cerdoService.eliminarCerdo(id);
    }

    @GetMapping("/{id}/vacunas")
    public List<HistorialVacuna> historialVacunas(@PathVariable Long id) {
        return cerdoService.obtenerHistorialVacunasPorCerdo(id);
    }
}
