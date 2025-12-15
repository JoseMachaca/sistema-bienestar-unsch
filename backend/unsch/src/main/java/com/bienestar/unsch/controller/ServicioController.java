package com.bienestar.unsch.controller;

import com.bienestar.unsch.dto.ServicioDTO;
import com.bienestar.unsch.model.Servicio;
import com.bienestar.unsch.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping
    public ResponseEntity<List<ServicioDTO>> listarTodos() {
        List<ServicioDTO> servicios = servicioService.listarTodos()
            .stream()
            .map(ServicioDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(servicios);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<ServicioDTO>> listarActivos() {
        List<ServicioDTO> servicios = servicioService.listarActivos()
            .stream()
            .map(ServicioDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(servicios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioDTO> obtenerPorId(@PathVariable Long id) {
        return servicioService.obtenerPorId(id)
            .map(servicio -> ResponseEntity.ok(new ServicioDTO(servicio)))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServicioDTO> crear(@RequestBody Servicio servicio) {
        Servicio nuevoServicio = servicioService.crear(servicio);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ServicioDTO(nuevoServicio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioDTO> actualizar(@PathVariable Long id, @RequestBody Servicio servicio) {
        try {
            Servicio servicioActualizado = servicioService.actualizar(id, servicio);
            return ResponseEntity.ok(new ServicioDTO(servicioActualizado));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            servicioService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
