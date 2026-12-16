package com.oo2.tpgrupalhito2grupo08.controllers.api;

import com.oo2.tpgrupalhito2grupo08.dtos.AltaPedidoDTO;
import com.oo2.tpgrupalhito2grupo08.dtos.PedidoDTO;
import com.oo2.tpgrupalhito2grupo08.entities.Pedido;
import com.oo2.tpgrupalhito2grupo08.exceptions.CajaCerradaException;
import com.oo2.tpgrupalhito2grupo08.exceptions.FechasInvalidasException;
import com.oo2.tpgrupalhito2grupo08.services.implementation.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.bind.DefaultValue;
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

    private PedidoService pedidoService;

    public PedidoRestController(PedidoService pedidoService){
        this.pedidoService=pedidoService;
    }


    @Operation(summary = "Buscar un pedidos por unidad y entre fechas",
               description = "En caso de no ingresar total minimo, solo se cumplen los demás filtros")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Consulta exitosa. Devuelve [] si la unidad no tiene pedidos.",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(
                    responseCode = "400",
                    description = "Error, id de unidad invalido o fechas invalidas",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(
                    responseCode = "403",
                    description = "El usuario autenticado debe tener el rol RESPONSABLE.",
                    content = @Content(mediaType = "application/json"))
    })    @GetMapping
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
            summary = "Registrar un pedido", description = "Requiere autenticacion de CAJERO",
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
                    description = "Error, Datos de entrada inválidos",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(
                    responseCode = "409",
                    description = "Error, Caja cerrada",
                    content = @Content(mediaType = "application/json"))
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
