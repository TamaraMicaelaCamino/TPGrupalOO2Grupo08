package com.oo2.tpgrupalhito2grupo08.repositories;

import com.oo2.tpgrupalhito2grupo08.entities.Festival;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IFestivalRepository extends JpaRepository<Festival,Long > {

    @Query("SELECT f FROM Festival f WHERE f.activo = true AND f.fechaFin >= CURRENT_DATE")
    List<Festival> buscarActivos();


    @Query("""
    SELECT f FROM Festival f
    LEFT JOIN FETCH f.costo
    WHERE LOWER(f.temporada) = LOWER(:temporada)
      AND f.activo = :activo
      AND f.fechaInicio = :fechaInicio
""")
    List<Festival> filtrar(@Param("temporada") String temporada,
                           @Param("activo") Boolean activo,
                           @Param("fechaInicio") LocalDate fechaInicio);

    boolean existsByNombreIgnoreCaseAndTemporadaIgnoreCaseAndFechaInicioBetween(
            String nombre, String temporada, LocalDate desde, LocalDate hasta);


}
