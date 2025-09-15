package com.example.popers.controler.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class customException {
    @ExceptionHandler(ProductNotFound.class)
    public ResponseEntity<APIError> productNotFound(ProductNotFound e) {
       APIError Error = new APIError();

       Error.setMessage(e.getMessage());
       Error.setStatus(HttpStatus.NOT_FOUND);
       Error.setTimestamp(LocalDateTime.now());

       return new ResponseEntity<>(Error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIError> exception(Exception e) {
        APIError Error = new APIError();
        Error.setMessage(e.getMessage());
        Error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        Error.setTimestamp(LocalDateTime.now());
        return new ResponseEntity<>(Error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
