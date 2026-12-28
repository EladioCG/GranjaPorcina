package com.gpg.granja_porcina_api.controller;

import com.gpg.granja_porcina_api.model.ProtocoloVacunacion;
import com.gpg.granja_porcina_api.model.Raza;
import com.gpg.granja_porcina_api.model.Vacuna;
import com.gpg.granja_porcina_api.service.CatalogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogos")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class CatalogoController {

    private final CatalogoService catalogoService;

    // --- RAZAS ---
    @GetMapping("/razas")
    public List<Raza> listarRazas() {
        return catalogoService.listarRazas();
    }

    @PostMapping("/razas")
    public Raza crearRaza(@RequestBody Raza raza) {
        return catalogoService.guardarRaza(raza);
    }

    // --- VACUNAS ---
    @GetMapping("/vacunas")
    public List<Vacuna> listarVacunas() {
        return catalogoService.listarVacunas();
    }

    @PostMapping("/vacunas")
    public Vacuna crearVacuna(@RequestBody Vacuna vacuna) {
        return catalogoService.guardarVacuna(vacuna);
    }

    @PutMapping("/vacunas/{id}")
    public Vacuna actualizarVacuna(@PathVariable Long id, @RequestBody Vacuna vacuna) {
        return catalogoService.actualizarVacuna(id, vacuna);
    }

    @DeleteMapping("/vacunas/{id}")
    public void eliminarVacuna(@PathVariable Long id) {
        catalogoService.eliminarVacuna(id);
    }

    // --- PROTOCOLOS ---
    @GetMapping("/protocolos")
    public List<ProtocoloVacunacion> listarTodosProtocolos() {
        return catalogoService.listarTodosLosProtocolos();
    }

    @GetMapping("/protocolos/lechones")
    public List<ProtocoloVacunacion> listarProtocolosLechones() {
        return catalogoService.listarProtocolosParaLechones();
    }

    @PostMapping("/protocolos")
    public ProtocoloVacunacion crearProtocolo(@RequestBody ProtocoloVacunacion protocolo) {
        return catalogoService.guardarProtocolo(protocolo);
    }
}
