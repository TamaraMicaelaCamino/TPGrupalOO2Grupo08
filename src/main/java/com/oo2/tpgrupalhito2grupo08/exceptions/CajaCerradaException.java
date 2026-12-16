package com.oo2.tpgrupalhito2grupo08.exceptions;

import org.springframework.web.client.HttpClientErrorException;

public class CajaCerradaException extends IllegalArgumentException {
    public CajaCerradaException(String message) {
        super(message);
    }
}
