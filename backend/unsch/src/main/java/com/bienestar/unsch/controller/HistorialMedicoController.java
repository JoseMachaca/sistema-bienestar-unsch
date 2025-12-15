package com.bienestar.unsch.controller;

import com.bienestar.unsch.dto.HistorialMedicoDTO;
import com.bienestar.unsch.model.HistorialMedico;
import com.bienestar.unsch.service.HistorialMedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/historial-medico")
public class HistorialMedicoController {

    @Autowired
    private HistorialMedicoService historialMedicoService;

    @GetMapping
    public ResponseEntity<List<HistorialMedicoDTO>> listarTodos() {
        List<HistorialMedicoDTO> historiales = historialMedicoService.listarTodos()
            .stream()
            .map(HistorialMedicoDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(historiales);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistorialMedicoDTO> obtenerPorId(@PathVariable Long id) {
        return historialMedicoService.obtenerPorId(id)
            .map(historial -> ResponseEntity.ok(new HistorialMedicoDTO(historial)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<HistorialMedicoDTO>> listarPorEstudiante(@PathVariable Long estudianteId) {
        List<HistorialMedicoDTO> historiales = historialMedicoService.listarPorEstudiante(estudianteId)
            .stream()
            .map(HistorialMedicoDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(historiales);
    }

    @GetMapping("/personal-medico/{personalMedicoId}")
    public ResponseEntity<List<HistorialMedicoDTO>> listarPorPersonalMedico(@PathVariable Long personalMedicoId) {
        List<HistorialMedicoDTO> historiales = historialMedicoService.listarPorPersonalMedico(personalMedicoId)
            .stream()
            .map(HistorialMedicoDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(historiales);
    }

    @GetMapping("/rango-fecha")
    public ResponseEntity<List<HistorialMedicoDTO>> listarPorRangoFecha(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        List<HistorialMedicoDTO> historiales = historialMedicoService.listarPorRangoFecha(inicio, fin)
            .stream()
            .map(HistorialMedicoDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(historiales);
    }

    @PostMapping
    public ResponseEntity<HistorialMedicoDTO> crear(@RequestBody HistorialMedico historialMedico) {
        HistorialMedico nuevoHistorial = historialMedicoService.crear(historialMedico);
        return ResponseEntity.status(HttpStatus.CREATED).body(new HistorialMedicoDTO(nuevoHistorial));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialMedicoDTO> actualizar(@PathVariable Long id, @RequestBody HistorialMedico historialMedico) {
        try {
            HistorialMedico historialActualizado = historialMedicoService.actualizar(id, historialMedico);
            return ResponseEntity.ok(new HistorialMedicoDTO(historialActualizado));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
