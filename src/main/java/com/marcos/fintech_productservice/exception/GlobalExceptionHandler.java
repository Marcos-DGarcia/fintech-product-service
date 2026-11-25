package com.marcos.fintech_productservice.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.*;
import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({ProductNotFoundException.class, AccountNotFoundException.class})
    public ResponseEntity<?> notFound(RuntimeException ex){return response(HttpStatus.NOT_FOUND,ex.getMessage());}
    @ExceptionHandler({IllegalArgumentException.class, InvalidAmountException.class})
    public ResponseEntity<?> badRequest(RuntimeException ex){return response(HttpStatus.BAD_REQUEST,ex.getMessage());}
    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<?> insufficient(InsufficientFundsException ex){return response(HttpStatus.UNPROCESSABLE_ENTITY,ex.getMessage());}
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> unexpected(){return response(HttpStatus.INTERNAL_SERVER_ERROR,"Unexpected internal error");}
    private ResponseEntity<?> response(HttpStatus status,String message){return ResponseEntity.status(status).body(Map.of("timestamp", LocalDateTime.now(),"status",status.value(),"error",message));}
}
