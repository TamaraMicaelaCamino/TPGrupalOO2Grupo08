package com.oo2.tpgrupalhito2grupo08.controllers.api;
import com.oo2.tpgrupalhito2grupo08.dtos.FestivalDTO;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import com.oo2.tpgrupalhito2grupo08.dtos.FestivalRequestDTO;
import com.oo2.tpgrupalhito2grupo08.services.IFestivalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Parameter;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/festivales")
@Tag(name = "Festival", description = "Operaciones sobre festivales")
public class FestivalRestController {

    private final IFestivalService festivalService;


    public FestivalRestController(IFestivalService festivalService) {

        this.festivalService = festivalService;

    }

    //POST (crear un festival)
    @Operation(summary = "Crear un festival",
            description = "Registra un nuevo festival y genera sus costos por defecto")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Festival creado"),
            @ApiResponse(responseCode = "409", description = "El festival ya existe",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                    {
                      "error": "Ya existe ese festival con esos valores en la BD"
                    }
                    """))),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos o fechas incoherentes",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "Nombre vacío",
                                            description = "El nombre del festival no puede estar vacío",
                                            value = "{\"nombre\": \"El nombre es obligatorio\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Nombre inválido",
                                            description = "El nombre no puede tener números ni símbolos",
                                            value = "{\"nombre\": \"El nombre solo puede contener letras\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Temporada inválida",
                                            description = "El valor ingresado para la temporada no está entre las opciones disponibles",
                                            value = "{\"temporada\": \"La temporada debe ser: Primavera, Verano, Otoño o Invierno\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Fechas incoherentes",
                                            description = "La fecha de finalización no puede ser anterior a la fecha de inicio",
                                            value = "{\"error\": \"La fecha de fin debe ser posterior a la fecha de inicio\"}"
                                    ),
                                    @ExampleObject(
                                            name = "JSON inválido",
                                            description = "El cuerpo de la petición contiene un formato JSON incorrecto",
                                            value = "{\"error\": \"El formato del JSON enviado no es válido\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Nombre muy largo",
                                            description = "El nombre supera los 45 caracteres",
                                            value = "{\"nombre\": \"El nombre no puede superar los 45 caracteres\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Sin temporada",
                                            description = "No se envió la temporada",
                                            value = "{\"temporada\": \"La temporada es obligatoria\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Sin fecha de inicio",
                                            description = "No se envió la fecha de inicio",
                                            value = "{\"fechaInicio\": \"La fecha de inicio es obligatoria\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Sin fecha de fin",
                                            description = "No se envió la fecha de fin",
                                            value = "{\"fechaFin\": \"La fecha de fin es obligatoria\"}"
                                    ),
                            }
                    )
            )
    })
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<FestivalDTO> postFestival(@Valid @RequestBody FestivalRequestDTO requestDTO) {
        return new ResponseEntity<>(festivalService.crearFestival(requestDTO), HttpStatus.CREATED);
    }

    //GET (filtra por temporada, activo y fecha de inicio)
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Listar festivales por temporada, activo y fecha de inicio",
            description ="Trae los festivales que coinciden con los datos ingresados" )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de festivales encontrados (vacía si no hay coincidencias)",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = FestivalDTO.class)))),

            @ApiResponse(responseCode = "400", description = "Datos de búsqueda inválidos",
                    content = @Content(mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "Temporada inválida",
                                            description = "El valor ingresado para la temporada no está entre las opciones disponibles",
                                            value = "{\"error\": \"La temporada debe ser: Primavera, Verano, Otoño o Invierno\"}"),
                                    @ExampleObject(name = "Fecha mal escrita",
                                            description = "La fecha de inicio tiene un formato incorrecto",
                                            value = "{\"error\": \"La fecha debe tener el formato AAAA-MM-DD\"}")

                            }))
    })
    public ResponseEntity<List<FestivalDTO>> getFestivales(
            @Parameter(description = "Temporada: Primavera, Verano, Otoño o Invierno", example = "Invierno")
            @RequestParam String temporada,

            @Parameter(description = "Estado del festival (true = activo, false = inactivo)", example = "true")
            @RequestParam Boolean activo,

            @Parameter(description = "Fecha de inicio del festival (AAAA-MM-DD)", example = "2026-07-10")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio) {

        if (!temporada.matches("(?iu)primavera|verano|otoño|invierno")) {
            throw new IllegalArgumentException(
                    "La temporada debe ser: Primavera, Verano, Otoño o Invierno");
        }

        return ResponseEntity.ok(festivalService.filtrar(temporada, activo, fechaInicio));
    }
}
