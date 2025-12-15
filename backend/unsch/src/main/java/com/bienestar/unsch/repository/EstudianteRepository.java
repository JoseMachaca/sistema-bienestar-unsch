package com.bienestar.unsch.repository;

import com.bienestar.unsch.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByCodigo(String codigo);

    List<Estudiante> findByEscuela(String escuela);

    List<Estudiante> findByFacultad(String facultad);

    boolean existsByCodigo(String codigo);

    List<Estudiante> findByActivoTrue();
}
