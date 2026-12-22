package com.kraniofab.cuentas.domain.exception;

public class CuentaNoEncontradaException extends RuntimeException {

    public CuentaNoEncontradaException(String numero) {
        super("No existe una cuenta con el número " + numero);
    }
}
