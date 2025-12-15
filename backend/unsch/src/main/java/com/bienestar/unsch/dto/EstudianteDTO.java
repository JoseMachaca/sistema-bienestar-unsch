package com.bienestar.unsch.dto;

import com.bienestar.unsch.model.Estudiante;
import java.time.LocalDate;

public class EstudianteDTO {

    private Long id;
    private String dni;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String codigo;
    private String escuela;
    private String facultad;
    private LocalDate fechaNacimiento;
    private String sexo;
    private String direccion;
    private String grupoSanguineo;
    private String contactoEmergencia;
    private String telefonoEmergencia;
    private Boolean activo;

    public EstudianteDTO() {}

    public EstudianteDTO(Estudiante estudiante) {
        this.id = estudiante.getId();
        this.dni = estudiante.getDni();
        this.nombres = estudiante.getNombres();
        this.apellidos = estudiante.getApellidos();
        this.email = estudiante.getEmail();
        this.telefono = estudiante.getTelefono();
        this.codigo = estudiante.getCodigo();
        this.escuela = estudiante.getEscuela();
        this.facultad = estudiante.getFacultad();
        this.fechaNacimiento = estudiante.getFechaNacimiento();
        this.sexo = estudiante.getSexo() != null ? estudiante.getSexo().toString() : null;
        this.direccion = estudiante.getDireccion();
        this.grupoSanguineo = estudiante.getGrupoSanguineo();
        this.contactoEmergencia = estudiante.getContactoEmergencia();
        this.telefonoEmergencia = estudiante.getTelefonoEmergencia();
        this.activo = estudiante.getActivo();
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEscuela() {
        return escuela;
    }

    public void setEscuela(String escuela) {
        this.escuela = escuela;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public String getContactoEmergencia() {
        return contactoEmergencia;
    }

    public void setContactoEmergencia(String contactoEmergencia) {
        this.contactoEmergencia = contactoEmergencia;
    }

    public String getTelefonoEmergencia() {
        return telefonoEmergencia;
    }

    public void setTelefonoEmergencia(String telefonoEmergencia) {
        this.telefonoEmergencia = telefonoEmergencia;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
