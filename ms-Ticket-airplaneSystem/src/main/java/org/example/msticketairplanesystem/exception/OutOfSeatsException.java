package org.example.msticketairplanesystem.exception;

public class OutOfSeatsException extends RuntimeException {
    public OutOfSeatsException(String message) {
        super(message);
    }
}
