package com.bienestar.unsch.controller;

import com.bienestar.unsch.dto.EstudianteDTO;
import com.bienestar.unsch.model.Estudiante;
import com.bienestar.unsch.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping
    public ResponseEntity<List<EstudianteDTO>> listarTodos() {
        List<EstudianteDTO> estudiantes = estudianteService.listarTodos()
            .stream()
            .map(EstudianteDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(estudiantes);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<EstudianteDTO>> listarActivos() {
        List<EstudianteDTO> estudiantes = estudianteService.listarActivos()
            .stream()
            .map(EstudianteDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(estudiantes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDTO> obtenerPorId(@PathVariable Long id) {
        return estudianteService.obtenerPorId(id)
            .map(estudiante -> ResponseEntity.ok(new EstudianteDTO(estudiante)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<EstudianteDTO> obtenerPorCodigo(@PathVariable String codigo) {
        return estudianteService.obtenerPorCodigo(codigo)
            .map(estudiante -> ResponseEntity.ok(new EstudianteDTO(estudiante)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/escuela/{escuela}")
    public ResponseEntity<List<EstudianteDTO>> listarPorEscuela(@PathVariable String escuela) {
        List<EstudianteDTO> estudiantes = estudianteService.listarPorEscuela(escuela)
            .stream()
            .map(EstudianteDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(estudiantes);
    }

    @PostMapping
    public ResponseEntity<EstudianteDTO> crear(@RequestBody Estudiante estudiante) {
        try {
            Estudiante nuevoEstudiante = estudianteService.crear(estudiante);
            return ResponseEntity.status(HttpStatus.CREATED).body(new EstudianteDTO(nuevoEstudiante));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstudianteDTO> actualizar(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        try {
            Estudiante estudianteActualizado = estudianteService.actualizar(id, estudiante);
            return ResponseEntity.ok(new EstudianteDTO(estudianteActualizado));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            estudianteService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
