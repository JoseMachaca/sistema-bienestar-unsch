package com.bienestar.unsch.controller;

import com.bienestar.unsch.dto.CitaMedicaDTO;
import com.bienestar.unsch.model.CitaMedica;
import com.bienestar.unsch.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/citas")
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService citaMedicaService;

    @GetMapping
    public ResponseEntity<List<CitaMedicaDTO>> listarTodas() {
        List<CitaMedicaDTO> citas = citaMedicaService.listarTodas()
            .stream()
            .map(CitaMedicaDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(citas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaMedicaDTO> obtenerPorId(@PathVariable Long id) {
        return citaMedicaService.obtenerPorId(id)
            .map(cita -> ResponseEntity.ok(new CitaMedicaDTO(cita)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<CitaMedicaDTO>> listarPorEstudiante(@PathVariable Long estudianteId) {
        List<CitaMedicaDTO> citas = citaMedicaService.listarPorEstudiante(estudianteId)
            .stream()
            .map(CitaMedicaDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(citas);
    }

    @GetMapping("/personal-medico/{personalMedicoId}")
    public ResponseEntity<List<CitaMedicaDTO>> listarPorPersonalMedico(@PathVariable Long personalMedicoId) {
        List<CitaMedicaDTO> citas = citaMedicaService.listarPorPersonalMedico(personalMedicoId)
            .stream()
            .map(CitaMedicaDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(citas);
    }

    @GetMapping("/servicio/{servicioId}")
    public ResponseEntity<List<CitaMedicaDTO>> listarPorServicio(@PathVariable Long servicioId) {
        List<CitaMedicaDTO> citas = citaMedicaService.listarPorServicio(servicioId)
            .stream()
            .map(CitaMedicaDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(citas);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<CitaMedicaDTO>> listarPorEstado(@PathVariable String estado) {
        try {
            CitaMedica.EstadoCita estadoCita = CitaMedica.EstadoCita.valueOf(estado.toUpperCase());
            List<CitaMedicaDTO> citas = citaMedicaService.listarPorEstado(estadoCita)
                .stream()
                .map(CitaMedicaDTO::new)
                .collect(Collectors.toList());
            return ResponseEntity.ok(citas);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/rango-fecha")
    public ResponseEntity<List<CitaMedicaDTO>> listarPorRangoFecha(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        List<CitaMedicaDTO> citas = citaMedicaService.listarPorRangoFecha(inicio, fin)
            .stream()
            .map(CitaMedicaDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(citas);
    }

    @PostMapping
    public ResponseEntity<CitaMedicaDTO> crear(@RequestBody CitaMedica citaMedica) {
        CitaMedica nuevaCita = citaMedicaService.crear(citaMedica);
        return ResponseEntity.status(HttpStatus.CREATED).body(new CitaMedicaDTO(nuevaCita));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitaMedicaDTO> actualizar(@PathVariable Long id, @RequestBody CitaMedica citaMedica) {
        try {
            CitaMedica citaActualizada = citaMedicaService.actualizar(id, citaMedica);
            return ResponseEntity.ok(new CitaMedicaDTO(citaActualizada));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<CitaMedicaDTO> cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        try {
            CitaMedica.EstadoCita nuevoEstado = CitaMedica.EstadoCita.valueOf(estado.toUpperCase());
            CitaMedica citaActualizada = citaMedicaService.cambiarEstado(id, nuevoEstado);
            return ResponseEntity.ok(new CitaMedicaDTO(citaActualizada));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        try {
            citaMedicaService.cancelar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
