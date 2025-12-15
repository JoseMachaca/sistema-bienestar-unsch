package com.bienestar.unsch.repository;

import com.bienestar.unsch.model.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {

    List<CitaMedica> findByEstudiante_Id(Long estudianteId);

    List<CitaMedica> findByPersonalMedico_Id(Long personalMedicoId);

    List<CitaMedica> findByServicio_Id(Long servicioId);

    List<CitaMedica> findByEstado(CitaMedica.EstadoCita estado);

    List<CitaMedica> findByEstudiante_IdAndEstado(Long estudianteId, CitaMedica.EstadoCita estado);

    @Query("SELECT c FROM CitaMedica c WHERE c.fechaHora BETWEEN :inicio AND :fin")
    List<CitaMedica> findByFechaHoraBetween(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

    @Query("SELECT c FROM CitaMedica c WHERE c.personalMedico.id = :personalMedicoId AND c.fechaHora BETWEEN :inicio AND :fin")
    List<CitaMedica> findByPersonalMedicoAndFechaHoraBetween(
        @Param("personalMedicoId") Long personalMedicoId,
        @Param("inicio") LocalDateTime inicio,
        @Param("fin") LocalDateTime fin
    );

    @Query("SELECT c FROM CitaMedica c WHERE c.estudiante.id = :estudianteId ORDER BY c.fechaHora DESC")
    List<CitaMedica> findByEstudianteOrderByFechaHoraDesc(@Param("estudianteId") Long estudianteId);
}
