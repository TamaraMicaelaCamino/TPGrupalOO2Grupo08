package com.oo2.tpgrupalhito2grupo08.dtos;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CostoDTO {
    private Long idCosto;
    private Double costoSuperficie;
    private Double costoMontaje;
    private Double plusElectricidad;
    private Double sueldoBase;
    private Double plusCocinero;
    private Double plusAyudante;
    private Double plusLavaplatos;
    private Double plusAntiguedad;

}
