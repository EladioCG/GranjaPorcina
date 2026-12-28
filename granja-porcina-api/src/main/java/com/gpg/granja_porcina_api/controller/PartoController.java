package com.gpg.granja_porcina_api.controller;

import com.gpg.granja_porcina_api.dto.IniciarMontaDTO;
import com.gpg.granja_porcina_api.dto.RegistrarPartoDTO;
import com.gpg.granja_porcina_api.model.Parto;
import com.gpg.granja_porcina_api.service.PartoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partos")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class PartoController {

    private final PartoService partoService;

    @GetMapping
    public List<Parto> listarTodos() {
        return partoService.listarTodos();
    }

    @GetMapping("/gestacion")
    public List<Parto> listarEnGestacion() {
        return partoService.listarEnGestacion();
    }

    @PostMapping("/monta")
    public Parto iniciarMonta(@RequestBody IniciarMontaDTO dto) {
        return partoService.iniciarMonta(dto);
    }

    @PutMapping("/{id}/registrar-parto")
    public Parto registrarParto(@PathVariable Long id, @RequestBody RegistrarPartoDTO dto) {
        return partoService.registrarParto(id, dto);
    }

    @PatchMapping("/{id}/destetar")
    public Parto marcarDestetado(@PathVariable Long id) {
        return partoService.marcarDestetado(id);
    }
}
