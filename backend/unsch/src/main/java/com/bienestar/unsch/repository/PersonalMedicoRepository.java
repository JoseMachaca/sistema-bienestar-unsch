package com.bienestar.unsch.repository;

import com.bienestar.unsch.model.PersonalMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonalMedicoRepository extends JpaRepository<PersonalMedico, Long> {

    Optional<PersonalMedico> findByNumeroColegiatura(String numeroColegiatura);

    List<PersonalMedico> findByEspecialidad(String especialidad);

    List<PersonalMedico> findByTipoPersonal(PersonalMedico.TipoPersonal tipoPersonal);

    List<PersonalMedico> findByServicio_Id(Long servicioId);

    List<PersonalMedico> findByActivoTrue();

    boolean existsByNumeroColegiatura(String numeroColegiatura);
}
