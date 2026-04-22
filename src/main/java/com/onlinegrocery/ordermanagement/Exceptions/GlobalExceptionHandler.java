package com.onlinegrocery.ordermanagement.Exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ResponseError> entityNotFoundErorHandler(EntityNotFoundException exc, HttpServletRequest request){
        ResponseError responseError = new ResponseError(exc.getMessage(),HttpStatus.NOT_FOUND.value(), LocalDateTime.now(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseError);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseError> genericHandler(Exception exc, HttpServletRequest request){
            ResponseError responseError = new ResponseError(exc.getMessage(),HttpStatus.NOT_FOUND.value(), LocalDateTime.now(), request.getRequestURI());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseError);
    }
}
