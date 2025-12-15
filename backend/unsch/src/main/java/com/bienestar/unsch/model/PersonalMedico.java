package com.bienestar.unsch.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "personal_medico")
public class PersonalMedico extends Usuario {

    @Column(name = "numero_colegiatura", unique = true, length = 20)
    private String numeroColegiatura;

    @Column(length = 100)
    private String especialidad;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_personal", nullable = false, length = 20)
    private TipoPersonal tipoPersonal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servicio_id")
    private Servicio servicio;

    @OneToMany(mappedBy = "personalMedico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CitaMedica> citas = new ArrayList<>();

    @OneToMany(mappedBy = "personalMedico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HistorialMedico> historiales = new ArrayList<>();

    public enum TipoPersonal {
        MEDICO,
        ENFERMERO,
        PSICOLOGO,
        ODONTOLOGO,
        NUTRICIONISTA
    }

    // Constructors
    public PersonalMedico() {
        super();
    }

    public PersonalMedico(String dni, String nombres, String apellidos, String email, String password,
                         String numeroColegiatura, String especialidad, TipoPersonal tipoPersonal) {
        super(dni, nombres, apellidos, email, password, Role.MEDICO);
        this.numeroColegiatura = numeroColegiatura;
        this.especialidad = especialidad;
        this.tipoPersonal = tipoPersonal;
    }

    // Getters and Setters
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

    public TipoPersonal getTipoPersonal() {
        return tipoPersonal;
    }

    public void setTipoPersonal(TipoPersonal tipoPersonal) {
        this.tipoPersonal = tipoPersonal;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public List<CitaMedica> getCitas() {
        return citas;
    }

    public void setCitas(List<CitaMedica> citas) {
        this.citas = citas;
    }

    public List<HistorialMedico> getHistoriales() {
        return historiales;
    }

    public void setHistoriales(List<HistorialMedico> historiales) {
        this.historiales = historiales;
    }
}
