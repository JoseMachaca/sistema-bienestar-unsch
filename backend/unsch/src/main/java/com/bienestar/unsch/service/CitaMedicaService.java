package com.bienestar.unsch.service;

import com.bienestar.unsch.model.CitaMedica;
import com.bienestar.unsch.repository.CitaMedicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CitaMedicaService {

    @Autowired
    private CitaMedicaRepository citaMedicaRepository;

    public CitaMedica crear(CitaMedica citaMedica) {
        citaMedica.setEstado(CitaMedica.EstadoCita.PENDIENTE);
        return citaMedicaRepository.save(citaMedica);
    }

    public CitaMedica actualizar(Long id, CitaMedica citaMedica) {
        CitaMedica citaExistente = citaMedicaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cita médica no encontrada con id: " + id));

        citaExistente.setFechaHora(citaMedica.getFechaHora());
        citaExistente.setMotivo(citaMedica.getMotivo());
        citaExistente.setPersonalMedico(citaMedica.getPersonalMedico());
        citaExistente.setServicio(citaMedica.getServicio());
        citaExistente.setObservaciones(citaMedica.getObservaciones());

        return citaMedicaRepository.save(citaExistente);
    }

    public CitaMedica cambiarEstado(Long id, CitaMedica.EstadoCita nuevoEstado) {
        CitaMedica cita = citaMedicaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cita médica no encontrada con id: " + id));
        cita.setEstado(nuevoEstado);
        return citaMedicaRepository.save(cita);
    }

    public void cancelar(Long id) {
        CitaMedica cita = citaMedicaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cita médica no encontrada con id: " + id));
        cita.setEstado(CitaMedica.EstadoCita.CANCELADA);
        citaMedicaRepository.save(cita);
    }

    @Transactional(readOnly = true)
    public Optional<CitaMedica> obtenerPorId(Long id) {
        return citaMedicaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<CitaMedica> listarTodas() {
        return citaMedicaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<CitaMedica> listarPorEstudiante(Long estudianteId) {
        return citaMedicaRepository.findByEstudianteOrderByFechaHoraDesc(estudianteId);
    }

    @Transactional(readOnly = true)
    public List<CitaMedica> listarPorPersonalMedico(Long personalMedicoId) {
        return citaMedicaRepository.findByPersonalMedico_Id(personalMedicoId);
    }

    @Transactional(readOnly = true)
    public List<CitaMedica> listarPorServicio(Long servicioId) {
        return citaMedicaRepository.findByServicio_Id(servicioId);
    }

    @Transactional(readOnly = true)
    public List<CitaMedica> listarPorEstado(CitaMedica.EstadoCita estado) {
        return citaMedicaRepository.findByEstado(estado);
    }

    @Transactional(readOnly = true)
    public List<CitaMedica> listarPorRangoFecha(LocalDateTime inicio, LocalDateTime fin) {
        return citaMedicaRepository.findByFechaHoraBetween(inicio, fin);
    }

    @Transactional(readOnly = true)
    public List<CitaMedica> listarPorPersonalYRangoFecha(Long personalMedicoId, LocalDateTime inicio, LocalDateTime fin) {
        return citaMedicaRepository.findByPersonalMedicoAndFechaHoraBetween(personalMedicoId, inicio, fin);
    }
}
