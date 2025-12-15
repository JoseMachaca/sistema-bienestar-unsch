package com.bienestar.unsch.dto;

import com.bienestar.unsch.model.PersonalMedico;

public class PersonalMedicoDTO {

    private Long id;
    private String dni;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String numeroColegiatura;
    private String especialidad;
    private String tipoPersonal;
    private Long servicioId;
    private String servicioNombre;
    private Boolean activo;

    public PersonalMedicoDTO() {}

    public PersonalMedicoDTO(PersonalMedico personalMedico) {
        this.id = personalMedico.getId();
        this.dni = personalMedico.getDni();
        this.nombres = personalMedico.getNombres();
        this.apellidos = personalMedico.getApellidos();
        this.email = personalMedico.getEmail();
        this.telefono = personalMedico.getTelefono();
        this.numeroColegiatura = personalMedico.getNumeroColegiatura();
        this.especialidad = personalMedico.getEspecialidad();
        this.tipoPersonal = personalMedico.getTipoPersonal() != null ? personalMedico.getTipoPersonal().toString() : null;
        this.servicioId = personalMedico.getServicio() != null ? personalMedico.getServicio().getId() : null;
        this.servicioNombre = personalMedico.getServicio() != null ? personalMedico.getServicio().getNombre() : null;
        this.activo = personalMedico.getActivo();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNumeroColegiatura() {
        return numeroColegiatura;
    }

    public void setNumeroColegiatura(String numeroColegiatura) {
        this.numeroColegiatura = numeroColegiatura;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTipoPersonal() {
        return tipoPersonal;
    }

    public void setTipoPersonal(String tipoPersonal) {
        this.tipoPersonal = tipoPersonal;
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

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
