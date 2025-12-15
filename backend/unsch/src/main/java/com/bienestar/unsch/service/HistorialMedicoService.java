package com.bienestar.unsch.service;

import com.bienestar.unsch.model.HistorialMedico;
import com.bienestar.unsch.repository.HistorialMedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HistorialMedicoService {

    @Autowired
    private HistorialMedicoRepository historialMedicoRepository;

    public HistorialMedico crear(HistorialMedico historialMedico) {
        return historialMedicoRepository.save(historialMedico);
    }

    public HistorialMedico actualizar(Long id, HistorialMedico historialMedico) {
        HistorialMedico historialExistente = historialMedicoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Historial médico no encontrado con id: " + id));

        historialExistente.setMotivo(historialMedico.getMotivo());
        historialExistente.setSintomas(historialMedico.getSintomas());
        historialExistente.setDiagnostico(historialMedico.getDiagnostico());
        historialExistente.setTratamiento(historialMedico.getTratamiento());
        historialExistente.setObservaciones(historialMedico.getObservaciones());
        historialExistente.setSignosVitales(historialMedico.getSignosVitales());
        historialExistente.setAlergias(historialMedico.getAlergias());
        historialExistente.setMedicamentosRecetados(historialMedico.getMedicamentosRecetados());
        historialExistente.setExamenesSolicitados(historialMedico.getExamenesSolicitados());

        return historialMedicoRepository.save(historialExistente);
    }

    @Transactional(readOnly = true)
    public Optional<HistorialMedico> obtenerPorId(Long id) {
        return historialMedicoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<HistorialMedico> listarTodos() {
        return historialMedicoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<HistorialMedico> listarPorEstudiante(Long estudianteId) {
        return historialMedicoRepository.findByEstudianteOrderByFechaAtencionDesc(estudianteId);
    }

    @Transactional(readOnly = true)
    public List<HistorialMedico> listarPorPersonalMedico(Long personalMedicoId) {
        return historialMedicoRepository.findByPersonalMedico_Id(personalMedicoId);
    }

    @Transactional(readOnly = true)
    public List<HistorialMedico> listarPorRangoFecha(LocalDateTime inicio, LocalDateTime fin) {
        return historialMedicoRepository.findByFechaAtencionBetween(inicio, fin);
    }

    @Transactional(readOnly = true)
    public List<HistorialMedico> listarPorEstudianteYRangoFecha(Long estudianteId, LocalDateTime inicio, LocalDateTime fin) {
        return historialMedicoRepository.findByEstudianteAndFechaAtencionBetween(estudianteId, inicio, fin);
    }
}
