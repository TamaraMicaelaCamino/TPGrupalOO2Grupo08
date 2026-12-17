package com.oo2.tpgrupalhito2grupo08.configuration;

import com.oo2.tpgrupalhito2grupo08.controllers.api.PedidoRestController;
import com.oo2.tpgrupalhito2grupo08.exceptions.*;
import java.util.Objects;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.web.method.annotation.HandlerMethodValidationException;;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice(assignableTypes = PedidoRestController.class)
public class PedidoExceptionHandler {

    @ExceptionHandler(FechasInvalidasException.class)
    public ResponseEntity<Map<String, String>> manejarFechasInvalidas(
            FechasInvalidasException exception) {

        return ResponseEntity.badRequest()
                .body(Map.of("mensaje", exception.getMessage()));
    }

    @ExceptionHandler(CajaCerradaException.class)
    public ResponseEntity<Map<String, String>> manejarCajaCerrada(
            CajaCerradaException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("mensaje", exception.getMessage()));
    }

    @ExceptionHandler(CantidadInvalidaException.class)
    public ResponseEntity<Map<String, String>> manejarCantidadInvalida(
            CantidadInvalidaException exception) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("mensaje", exception.getMessage()));
    }

    @ExceptionHandler(PlatoInexistenteException.class)
    public ResponseEntity<Map<String, String>> manejarPlatoInexistente(
            PlatoInexistenteException exception) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("mensaje", exception.getMessage()));
    }

    @ExceptionHandler(PlatoInvalidoException.class)
    public ResponseEntity<Map<String, String>> manejarPlatoInvalido(
            PlatoInvalidoException exception) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("mensaje", exception.getMessage()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> manejoJSONInvalido(HttpMessageNotReadableException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje","El formato del JSON enviado no es válido"));
    }
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<Map<String, String>> manejarValidacionPedido(
            HandlerMethodValidationException excepcion) {
        String mensaje = excepcion.getAllErrors().stream()
                .map(MessageSourceResolvable::getDefaultMessage)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse("Los datos del pedido son inválidos");

        return ResponseEntity.status(excepcion.getStatusCode())
                .body(Map.of("mensaje", mensaje));
    }
}

