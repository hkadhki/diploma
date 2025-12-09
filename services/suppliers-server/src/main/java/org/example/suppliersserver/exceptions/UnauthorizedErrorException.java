package org.example.suppliersserver.exceptions;

public class UnauthorizedErrorException extends IllegalArgumentException {
    public UnauthorizedErrorException(String msg) {
        super(msg);
    }
}
