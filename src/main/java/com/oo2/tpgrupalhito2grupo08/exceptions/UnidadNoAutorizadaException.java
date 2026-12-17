package com.oo2.tpgrupalhito2grupo08.exceptions;

import org.springframework.security.access.AccessDeniedException;

public class UnidadNoAutorizadaException extends AccessDeniedException {
    public UnidadNoAutorizadaException(String mensaje) {
        super(mensaje);
    }
}