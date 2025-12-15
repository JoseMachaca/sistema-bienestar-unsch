package com.bienestar.unsch.service;

import com.bienestar.unsch.model.PersonalMedico;
import com.bienestar.unsch.repository.PersonalMedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PersonalMedicoService {

    @Autowired
    private PersonalMedicoRepository personalMedicoRepository;

    public PersonalMedico crear(PersonalMedico personalMedico) {
        if (personalMedico.getNumeroColegiatura() != null &&
            personalMedicoRepository.existsByNumeroColegiatura(personalMedico.getNumeroColegiatura())) {
            throw new RuntimeException("Ya existe personal médico con el número de colegiatura: " +
                personalMedico.getNumeroColegiatura());
        }
        return personalMedicoRepository.save(personalMedico);
    }

    public PersonalMedico actualizar(Long id, PersonalMedico personalMedico) {
        PersonalMedico personalExistente = personalMedicoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Personal médico no encontrado con id: " + id));

        personalExistente.setNombres(personalMedico.getNombres());
        personalExistente.setApellidos(personalMedico.getApellidos());
        personalExistente.setEmail(personalMedico.getEmail());
        personalExistente.setTelefono(personalMedico.getTelefono());
        personalExistente.setEspecialidad(personalMedico.getEspecialidad());
        personalExistente.setTipoPersonal(personalMedico.getTipoPersonal());
        personalExistente.setServicio(personalMedico.getServicio());

        return personalMedicoRepository.save(personalExistente);
    }

    public void eliminar(Long id) {
        PersonalMedico personalMedico = personalMedicoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Personal médico no encontrado con id: " + id));
        personalMedico.setActivo(false);
        personalMedicoRepository.save(personalMedico);
    }

    @Transactional(readOnly = true)
    public Optional<PersonalMedico> obtenerPorId(Long id) {
        return personalMedicoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<PersonalMedico> obtenerPorNumeroColegiatura(String numeroColegiatura) {
        return personalMedicoRepository.findByNumeroColegiatura(numeroColegiatura);
    }

    @Transactional(readOnly = true)
    public List<PersonalMedico> listarTodos() {
        return personalMedicoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<PersonalMedico> listarActivos() {
        return personalMedicoRepository.findByActivoTrue();
    }

    @Transactional(readOnly = true)
    public List<PersonalMedico> listarPorEspecialidad(String especialidad) {
        return personalMedicoRepository.findByEspecialidad(especialidad);
    }

    @Transactional(readOnly = true)
    public List<PersonalMedico> listarPorTipo(PersonalMedico.TipoPersonal tipoPersonal) {
        return personalMedicoRepository.findByTipoPersonal(tipoPersonal);
    }

    @Transactional(readOnly = true)
    public List<PersonalMedico> listarPorServicio(Long servicioId) {
        return personalMedicoRepository.findByServicio_Id(servicioId);
    }
}
