package org.example.parser.exceptions;

import java.io.IOException;

public class NotFoundElementException extends RuntimeException {
    public NotFoundElementException(String message) {
        super(message);
    }
}
