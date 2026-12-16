package com.oo2.tpgrupalhito2grupo08.dtos;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
@Getter @Setter
@Schema(description = "Atributos para crear un festival. Los datos del costo se asignan automáticamente")
public class FestivalRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 45, message = "El nombre no puede superar los 45 caracteres")
    @Pattern(regexp = "^[\\p{L} ]*$", message = "El nombre solo puede contener letras")
    @Schema(example = "Festival de la Cerveza")
    private String nombre;

    @NotBlank(message = "La temporada es obligatoria")
    @Pattern(
            regexp = "(?iu)^(primavera|verano|otoño|invierno)$",
            message = "La temporada debe ser: Primavera, Verano, Otoño o Invierno"
    )
    @Schema(example = "Invierno", allowableValues = {"Primavera", "Verano", "Otoño", "Invierno"})
    private String temporada;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDate fechaFin;


    @Schema(description = "Indica si el festival está activo. Por defecto, es true.", example = "true", defaultValue = "true")
    private Boolean activo = true;

}
