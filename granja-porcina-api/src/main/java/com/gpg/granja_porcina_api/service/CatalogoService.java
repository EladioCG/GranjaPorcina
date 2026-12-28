package com.gpg.granja_porcina_api.service;

import com.gpg.granja_porcina_api.model.AplicaA;
import com.gpg.granja_porcina_api.model.ProtocoloVacunacion;
import com.gpg.granja_porcina_api.model.Raza;
import com.gpg.granja_porcina_api.model.Vacuna;
import com.gpg.granja_porcina_api.repository.ProtocoloVacunacionRepository;
import com.gpg.granja_porcina_api.repository.RazaRepository;
import com.gpg.granja_porcina_api.repository.VacunaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CatalogoService {

    private final RazaRepository razaRepository;
    private final VacunaRepository vacunaRepository;
    private final ProtocoloVacunacionRepository protocoloRepository;

    // --- RAZAS ---
    public List<Raza> listarRazas() {
        return razaRepository.findAll();
    }

    public Raza guardarRaza(Raza raza) {
        return razaRepository.save(raza);
    }

    // --- VACUNAS ---
    public List<Vacuna> listarVacunas() {
        return vacunaRepository.findAll();
    }

    public Vacuna guardarVacuna(Vacuna vacuna) {
        return vacunaRepository.save(vacuna);
    }

    public Vacuna actualizarVacuna(Long id, Vacuna datos) {
        Vacuna vacuna = vacunaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacuna no encontrada"));
        vacuna.setNombreVacuna(datos.getNombreVacuna());
        vacuna.setDescripcion(datos.getDescripcion());
        return vacunaRepository.save(vacuna);
    }

    public void eliminarVacuna(Long id) {
        vacunaRepository.deleteById(id);
    }

    // --- PROTOCOLOS DE VACUNACIÓN ---
    public List<ProtocoloVacunacion> listarTodosLosProtocolos() {
        return protocoloRepository.findAll();
    }

    // Devuelve solo los protocolos de LECHON para los checkboxes al registrar parto
    public List<ProtocoloVacunacion> listarProtocolosParaLechones() {
        return protocoloRepository.findByAplicaA(AplicaA.LECHON);
    }

    public ProtocoloVacunacion guardarProtocolo(ProtocoloVacunacion protocolo) {
        return protocoloRepository.save(protocolo);
    }
}
