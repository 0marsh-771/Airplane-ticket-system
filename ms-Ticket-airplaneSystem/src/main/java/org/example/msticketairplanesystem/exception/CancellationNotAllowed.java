package org.example.msticketairplanesystem.exception;

public class CancellationNotAllowed extends RuntimeException {
    public CancellationNotAllowed(String message) {
        super(message);
    }
}
