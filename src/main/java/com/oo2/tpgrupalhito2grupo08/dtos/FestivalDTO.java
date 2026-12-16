package com.oo2.tpgrupalhito2grupo08.dtos;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@JsonPropertyOrder({"idFestival", "nombre", "temporada", "fechaInicio", "fechaFin", "activo", "costo"})
public class FestivalDTO {

    private Long idFestival;

    private String nombre;

    private String temporada;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    private boolean activo;

    private CostoDTO costo;
}
