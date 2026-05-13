package com.cliente.ms_cliente.exception;


// Esta clase es solo un "nombre" para nuestro error específico
public class RecursoDuplicadoException extends RuntimeException {
    public RecursoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
