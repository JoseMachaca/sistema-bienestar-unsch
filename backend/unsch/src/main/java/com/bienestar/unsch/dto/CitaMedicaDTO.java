package com.bienestar.unsch.dto;

import com.bienestar.unsch.model.CitaMedica;
import java.time.LocalDateTime;

public class CitaMedicaDTO {

    private Long id;
    private Long estudianteId;
    private String estudianteNombre;
    private String estudianteCodigo;
    private Long personalMedicoId;
    private String personalMedicoNombre;
    private Long servicioId;
    private String servicioNombre;
    private LocalDateTime fechaHora;
    private String motivo;
    private String estado;
    private String observaciones;
    private LocalDateTime fechaCreacion;

    public CitaMedicaDTO() {}

    public CitaMedicaDTO(CitaMedica citaMedica) {
        this.id = citaMedica.getId();
        this.estudianteId = citaMedica.getEstudiante().getId();
        this.estudianteNombre = citaMedica.getEstudiante().getNombres() + " " + citaMedica.getEstudiante().getApellidos();
        this.estudianteCodigo = citaMedica.getEstudiante().getCodigo();
        this.personalMedicoId = citaMedica.getPersonalMedico() != null ? citaMedica.getPersonalMedico().getId() : null;
        this.personalMedicoNombre = citaMedica.getPersonalMedico() != null ?
            citaMedica.getPersonalMedico().getNombres() + " " + citaMedica.getPersonalMedico().getApellidos() : null;
        this.servicioId = citaMedica.getServicio().getId();
        this.servicioNombre = citaMedica.getServicio().getNombre();
        this.fechaHora = citaMedica.getFechaHora();
        this.motivo = citaMedica.getMotivo();
        this.estado = citaMedica.getEstado().toString();
        this.observaciones = citaMedica.getObservaciones();
        this.fechaCreacion = citaMedica.getFechaCreacion();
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

    public Long getServicioId() {
        return servicioId;
    }

    public void setServicioId(Long servicioId) {
        this.servicioId = servicioId;
    }

    public String getServicioNombre() {
        return servicioNombre;
    }

    public void setServicioNombre(String servicioNombre) {
        this.servicioNombre = servicioNombre;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
