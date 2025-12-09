package org.example.suppliersserver.exceptions;

public class ErrorInputDataException extends IllegalArgumentException {
    public ErrorInputDataException(String msg) {
        super(msg);
    }
}
