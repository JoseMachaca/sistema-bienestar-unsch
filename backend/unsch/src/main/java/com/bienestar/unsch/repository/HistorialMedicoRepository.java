package com.bienestar.unsch.repository;

import com.bienestar.unsch.model.HistorialMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HistorialMedicoRepository extends JpaRepository<HistorialMedico, Long> {

    List<HistorialMedico> findByEstudiante_Id(Long estudianteId);

    List<HistorialMedico> findByPersonalMedico_Id(Long personalMedicoId);

    @Query("SELECT h FROM HistorialMedico h WHERE h.estudiante.id = :estudianteId ORDER BY h.fechaAtencion DESC")
    List<HistorialMedico> findByEstudianteOrderByFechaAtencionDesc(@Param("estudianteId") Long estudianteId);

    @Query("SELECT h FROM HistorialMedico h WHERE h.fechaAtencion BETWEEN :inicio AND :fin")
    List<HistorialMedico> findByFechaAtencionBetween(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

    @Query("SELECT h FROM HistorialMedico h WHERE h.estudiante.id = :estudianteId AND h.fechaAtencion BETWEEN :inicio AND :fin")
    List<HistorialMedico> findByEstudianteAndFechaAtencionBetween(
        @Param("estudianteId") Long estudianteId,
        @Param("inicio") LocalDateTime inicio,
        @Param("fin") LocalDateTime fin
    );
}
