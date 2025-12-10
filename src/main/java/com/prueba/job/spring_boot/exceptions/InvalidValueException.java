package com.prueba.job.spring_boot.exceptions;

public class InvalidValueException extends RuntimeException {
    public InvalidValueException (String mensaje){
        super(mensaje);
    }
}
