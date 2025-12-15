package com.bienestar.unsch.service;

import com.bienestar.unsch.model.Estudiante;
import com.bienestar.unsch.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    public Estudiante crear(Estudiante estudiante) {
        if (estudianteRepository.existsByCodigo(estudiante.getCodigo())) {
            throw new RuntimeException("Ya existe un estudiante con el código: " + estudiante.getCodigo());
        }
        return estudianteRepository.save(estudiante);
    }

    public Estudiante actualizar(Long id, Estudiante estudiante) {
        Estudiante estudianteExistente = estudianteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + id));

        estudianteExistente.setNombres(estudiante.getNombres());
        estudianteExistente.setApellidos(estudiante.getApellidos());
        estudianteExistente.setEmail(estudiante.getEmail());
        estudianteExistente.setTelefono(estudiante.getTelefono());
        estudianteExistente.setEscuela(estudiante.getEscuela());
        estudianteExistente.setFacultad(estudiante.getFacultad());
        estudianteExistente.setFechaNacimiento(estudiante.getFechaNacimiento());
        estudianteExistente.setSexo(estudiante.getSexo());
        estudianteExistente.setDireccion(estudiante.getDireccion());
        estudianteExistente.setGrupoSanguineo(estudiante.getGrupoSanguineo());
        estudianteExistente.setContactoEmergencia(estudiante.getContactoEmergencia());
        estudianteExistente.setTelefonoEmergencia(estudiante.getTelefonoEmergencia());

        return estudianteRepository.save(estudianteExistente);
    }

    public void eliminar(Long id) {
        Estudiante estudiante = estudianteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + id));
        estudiante.setActivo(false);
        estudianteRepository.save(estudiante);
    }

    @Transactional(readOnly = true)
    public Optional<Estudiante> obtenerPorId(Long id) {
        return estudianteRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Estudiante> obtenerPorCodigo(String codigo) {
        return estudianteRepository.findByCodigo(codigo);
    }

    @Transactional(readOnly = true)
    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Estudiante> listarActivos() {
        return estudianteRepository.findByActivoTrue();
    }

    @Transactional(readOnly = true)
    public List<Estudiante> listarPorEscuela(String escuela) {
        return estudianteRepository.findByEscuela(escuela);
    }

    @Transactional(readOnly = true)
    public List<Estudiante> listarPorFacultad(String facultad) {
        return estudianteRepository.findByFacultad(facultad);
    }
}
