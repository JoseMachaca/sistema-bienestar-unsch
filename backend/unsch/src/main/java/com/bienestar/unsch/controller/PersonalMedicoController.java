package com.bienestar.unsch.controller;

import com.bienestar.unsch.dto.PersonalMedicoDTO;
import com.bienestar.unsch.model.PersonalMedico;
import com.bienestar.unsch.service.PersonalMedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/personal-medico")
public class PersonalMedicoController {

    @Autowired
    private PersonalMedicoService personalMedicoService;

    @GetMapping
    public ResponseEntity<List<PersonalMedicoDTO>> listarTodos() {
        List<PersonalMedicoDTO> personalMedico = personalMedicoService.listarTodos()
            .stream()
            .map(PersonalMedicoDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(personalMedico);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<PersonalMedicoDTO>> listarActivos() {
        List<PersonalMedicoDTO> personalMedico = personalMedicoService.listarActivos()
            .stream()
            .map(PersonalMedicoDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(personalMedico);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonalMedicoDTO> obtenerPorId(@PathVariable Long id) {
        return personalMedicoService.obtenerPorId(id)
            .map(personal -> ResponseEntity.ok(new PersonalMedicoDTO(personal)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<PersonalMedicoDTO>> listarPorEspecialidad(@PathVariable String especialidad) {
        List<PersonalMedicoDTO> personalMedico = personalMedicoService.listarPorEspecialidad(especialidad)
            .stream()
            .map(PersonalMedicoDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(personalMedico);
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<PersonalMedicoDTO>> listarPorTipo(@PathVariable String tipo) {
        try {
            PersonalMedico.TipoPersonal tipoPersonal = PersonalMedico.TipoPersonal.valueOf(tipo.toUpperCase());
            List<PersonalMedicoDTO> personalMedico = personalMedicoService.listarPorTipo(tipoPersonal)
                .stream()
                .map(PersonalMedicoDTO::new)
                .collect(Collectors.toList());
            return ResponseEntity.ok(personalMedico);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<PersonalMedicoDTO> crear(@RequestBody PersonalMedico personalMedico) {
        try {
            PersonalMedico nuevoPersonal = personalMedicoService.crear(personalMedico);
            return ResponseEntity.status(HttpStatus.CREATED).body(new PersonalMedicoDTO(nuevoPersonal));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonalMedicoDTO> actualizar(@PathVariable Long id, @RequestBody PersonalMedico personalMedico) {
        try {
            PersonalMedico personalActualizado = personalMedicoService.actualizar(id, personalMedico);
            return ResponseEntity.ok(new PersonalMedicoDTO(personalActualizado));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            personalMedicoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
