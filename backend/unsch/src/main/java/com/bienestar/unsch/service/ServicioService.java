package com.bienestar.unsch.service;

import com.bienestar.unsch.model.Servicio;
import com.bienestar.unsch.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    public Servicio crear(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    public Servicio actualizar(Long id, Servicio servicio) {
        Servicio servicioExistente = servicioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id: " + id));

        servicioExistente.setNombre(servicio.getNombre());
        servicioExistente.setDescripcion(servicio.getDescripcion());
        servicioExistente.setUbicacion(servicio.getUbicacion());
        servicioExistente.setActivo(servicio.getActivo());

        return servicioRepository.save(servicioExistente);
    }

    public void eliminar(Long id) {
        Servicio servicio = servicioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id: " + id));
        servicio.setActivo(false);
        servicioRepository.save(servicio);
    }

    @Transactional(readOnly = true)
    public Optional<Servicio> obtenerPorId(Long id) {
        return servicioRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Servicio> obtenerPorNombre(String nombre) {
        return servicioRepository.findByNombre(nombre);
    }

    @Transactional(readOnly = true)
    public List<Servicio> listarTodos() {
        return servicioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Servicio> listarActivos() {
        return servicioRepository.findByActivoTrue();
    }

    @Transactional(readOnly = true)
    public List<Servicio> listarPorUbicacion(String ubicacion) {
        return servicioRepository.findByUbicacion(ubicacion);
    }
}
