package com.oo2.tpgrupalhito2grupo08.controllers.api;

import com.oo2.tpgrupalhito2grupo08.dtos.AltaPedidoDTO;
import com.oo2.tpgrupalhito2grupo08.dtos.PedidoDTO;
import com.oo2.tpgrupalhito2grupo08.services.implementation.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/pedidos")

public class PedidoRestController {

    private final PedidoService pedidoService;

    public PedidoRestController(PedidoService pedidoService){
        this.pedidoService=pedidoService;
    }


    @Operation(tags = "Pedidos",
            summary = "Solo responsable | Consultar pedidos",
            description = "Requiere el rol RESPONSABLE. Filtra por unidad propia, rango de fechas y total mínimo opcional.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description ="Consulta exitosa. Devuelve [] si la unidad no tiene pedidos",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(
                    responseCode = "400",
                    description = "Parámetros de búsqueda inválidos o incompletos",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "Falta fechaDesde",
                                            value = "{\"mensaje\":\"Falta el parámetro fechaDesde\"}"
                                    ),
                                    @ExampleObject(
                                            name = "ID no numérico",
                                            value = "{\"mensaje\":\"El ID de la unidad de venta debe ser un número entero\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Fecha inválida",
                                            value = "{\"mensaje\":\"Las fechas deben ser válidas y tener formato AAAA-MM-DD\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Total mínimo no numérico",
                                            value = "{\"mensaje\":\"El total mínimo debe ser un número\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Rango invertido",
                                            value = "{\"mensaje\":\"Fechas no validas\"}"
                                    )
                            }
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Se requiere el rol RESPONSABLE y acceso a la unidad solicitada",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Unidad de otro responsable",
                                    value = "{\"mensaje\":\"La unidad de venta pertenece a otro responsable\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "La unidad de venta no existe",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\"mensaje\":\"Unidad de venta no encontrada\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Se requiere iniciar sesión"
            )
    })
    @GetMapping
    @PreAuthorize("hasRole('RESPONSABLE')")
    public List<PedidoDTO> pedidosPorUnidadEntreFechasYTotalMinimo(@RequestParam("idUnidadDeVenta") Long idUnidadDeVenta,
                                                            @RequestParam("fechaDesde")
                                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
                                                            @RequestParam("fechaHasta")
                                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta,
                                                            @RequestParam(value = "totalMinimo", defaultValue = "0") double totalMinimo,
                                                            Principal principal){
        return pedidoService.pedidosPorUnidadEntreFechasYTotalMinimo(idUnidadDeVenta, fechaDesde, fechaHasta, totalMinimo ,principal.getName());
    }

    @Operation(
            tags = "Pedidos",
            summary = "Solo cajero | Registrar pedido",
            description = "Requiere el rol EMPLEADO. Ingrese los platos y sus cantidades.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(schema = @Schema(implementation = AltaPedidoDTO.class),
                    examples =  {
                            @ExampleObject(
                                        name = "Pedido con dos platos",
                                        value = """
                                                          {
                                                                "detalles": [
                                                                          { "idPlato": 5, "cantidad": 2 },
                                                                          { "idPlato": 6, "cantidad": 1 }
                                                                            ]
                                                          }
                                                """
                                           ),
                            @ExampleObject(
                                        name="Pedido erroneo",
                                        value = """
                                                          {
                                                                "detalles": [
                                                                          { "idPlato": -1, "cantidad": 0 }
                                                                            ]
                                                          }                                                
                                                """
                                           )
                                }
                    )
            )

    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Pedido registrado correctamente",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos del pedido inválidos",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "JSON inválido",
                                            value = "{\"mensaje\":\"El formato del JSON enviado no es válido\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Plato inexistente",
                                            value = "{\"mensaje\":\"error, id erroneo\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Plato de otra unidad",
                                            value = "{\"mensaje\":\"El plato no pertenece a la unidad del cajero\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Cantidad inválida",
                                            value = "{\"mensaje\":\"La cantidad debe ser mayor que cero\"}"
                                    ),
                                    @ExampleObject(
                                            name = "Detalle nulo",
                                            value = "{\"mensaje\":\"Cada detalle del pedido es obligatorio\"}"
                                    )
                            }
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Error, Caja cerrada",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(
                    responseCode = "401",
                    description = "Se requiere iniciar sesión",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(
                  responseCode = "403",
                  description = "El usuario autenticado debe tener el rol CAJERO",
                  content = @Content(mediaType = "application/json")),
    })
    @PostMapping
    @PreAuthorize("hasRole('EMPLEADO')")
    public ResponseEntity<Map<String, Long>> altaPedido(
            @NotNull @Valid @RequestBody AltaPedidoDTO pedido,
            Principal principal) {

        Long idPedido = pedidoService.altaPedido(pedido, principal.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("ID pedido creado:", idPedido));
    }
}
