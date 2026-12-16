package org.example.msticketairplanesystem.exception;

public class TicketAlreadyCanceledException extends RuntimeException {
    public TicketAlreadyCanceledException(String message) {
        super(message);
    }
}
