package com.oo2.tpgrupalhito2grupo08.controllers.api;

import com.oo2.tpgrupalhito2grupo08.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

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
}

