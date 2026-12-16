package org.example.msticketairplanesystem.controller;

import org.example.msticketairplanesystem.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TicketNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleTicketNotFoundException(TicketNotFoundException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.TICKET_NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(SeatNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleSeatNotFoundException(SeatNotFoundException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.SEAT_NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(OutOfSeatsException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleOutOfSeatException(OutOfSeatsException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.OUT_OF_SEAT_EXCEPTION_CODE);
    }

    @ExceptionHandler(TicketAlreadyCanceledException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleTicketAlreadyCanceledException(TicketAlreadyCanceledException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.TICKET_ALREADY_CANCELED_EXCEPTION_CODE);
    }

    @ExceptionHandler(CancellationNotAllowed.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleCancellationNotAllowedException(CancellationNotAllowed ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.CANCELLATION_NOT_ALLOWED_EXCEPTION_CODE);
    }
}
