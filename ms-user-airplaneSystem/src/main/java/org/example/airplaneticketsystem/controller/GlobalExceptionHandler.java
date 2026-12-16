package org.example.airplaneticketsystem.controller;

import org.example.airplaneticketsystem.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleUserNotFoundException(UserNotFoundException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.NOT_FOUND_EXCEPTION_CODE);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralExceptionResponse handleEmailAlreadyExistsException(EmailAlreadyExistsException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.EMAIL_ALREADY_EXISTS_CODE);
    }

    @ExceptionHandler(NumberAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralExceptionResponse handleNumberAlreadyExistsException(NumberAlreadyExistsException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.NUMBER_ALREADY_EXISTS_CODE);
    }

}
