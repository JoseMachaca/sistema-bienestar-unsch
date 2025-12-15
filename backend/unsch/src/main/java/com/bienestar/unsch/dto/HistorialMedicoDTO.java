package com.bienestar.unsch.dto;

import com.bienestar.unsch.model.HistorialMedico;
import java.time.LocalDateTime;

public class HistorialMedicoDTO {

    private Long id;
    private Long estudianteId;
    private String estudianteNombre;
    private String estudianteCodigo;
    private Long personalMedicoId;
    private String personalMedicoNombre;
    private LocalDateTime fechaAtencion;
    private String motivo;
    private String sintomas;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private String signosVitales;
    private String alergias;
    private String medicamentosRecetados;
    private String examenesSolicitados;

    public HistorialMedicoDTO() {}

    public HistorialMedicoDTO(HistorialMedico historial) {
        this.id = historial.getId();
        this.estudianteId = historial.getEstudiante().getId();
        this.estudianteNombre = historial.getEstudiante().getNombres() + " " + historial.getEstudiante().getApellidos();
        this.estudianteCodigo = historial.getEstudiante().getCodigo();
        this.personalMedicoId = historial.getPersonalMedico().getId();
        this.personalMedicoNombre = historial.getPersonalMedico().getNombres() + " " +
            historial.getPersonalMedico().getApellidos();
        this.fechaAtencion = historial.getFechaAtencion();
        this.motivo = historial.getMotivo();
        this.sintomas = historial.getSintomas();
        this.diagnostico = historial.getDiagnostico();
        this.tratamiento = historial.getTratamiento();
        this.observaciones = historial.getObservaciones();
        this.signosVitales = historial.getSignosVitales();
        this.alergias = historial.getAlergias();
        this.medicamentosRecetados = historial.getMedicamentosRecetados();
        this.examenesSolicitados = historial.getExamenesSolicitados();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getEstudianteNombre() {
        return estudianteNombre;
    }

    public void setEstudianteNombre(String estudianteNombre) {
        this.estudianteNombre = estudianteNombre;
    }

    public String getEstudianteCodigo() {
        return estudianteCodigo;
    }

    public void setEstudianteCodigo(String estudianteCodigo) {
        this.estudianteCodigo = estudianteCodigo;
    }

    public Long getPersonalMedicoId() {
        return personalMedicoId;
    }

    public void setPersonalMedicoId(Long personalMedicoId) {
        this.personalMedicoId = personalMedicoId;
    }

    public String getPersonalMedicoNombre() {
        return personalMedicoNombre;
    }

    public void setPersonalMedicoNombre(String personalMedicoNombre) {
        this.personalMedicoNombre = personalMedicoNombre;
    }

    public LocalDateTime getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(LocalDateTime fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getSignosVitales() {
        return signosVitales;
    }

    public void setSignosVitales(String signosVitales) {
        this.signosVitales = signosVitales;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getMedicamentosRecetados() {
        return medicamentosRecetados;
    }

    public void setMedicamentosRecetados(String medicamentosRecetados) {
        this.medicamentosRecetados = medicamentosRecetados;
    }

    public String getExamenesSolicitados() {
        return examenesSolicitados;
    }

    public void setExamenesSolicitados(String examenesSolicitados) {
        this.examenesSolicitados = examenesSolicitados;
    }
}
