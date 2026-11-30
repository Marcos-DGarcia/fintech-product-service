
package com.marcos.fintech_productservice.exception;

import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // NOT FOUND
    @ExceptionHandler({
            ProductNotFoundException.class,
            AccountNotFoundException.class
    })
    public ResponseEntity<?> notFound(RuntimeException ex) {

        return response(HttpStatus.NOT_FOUND, ex.getMessage());
    }


    // BAD REQUEST
    @ExceptionHandler({
            IllegalArgumentException.class,
            InvalidAmountException.class
    })
    public ResponseEntity<?> badRequest(RuntimeException ex) {

        return response(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // VALIDATION ERRORS
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> validationErrors(
            MethodArgumentNotValidException ex
    ) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return response(HttpStatus.BAD_REQUEST, message);
    }


    // INSUFFICIENT FUNDS
    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<?> insufficient(InsufficientFundsException ex) {

        return response(
                HttpStatus.UNPROCESSABLE_ENTITY,
                ex.getMessage()
        );
    }


    // ACCOUNT HAS BALANCE
    @ExceptionHandler(AccountHasBalanceException.class)
    public ResponseEntity<?> accountHasBalance(AccountHasBalanceException ex) {

        return response(HttpStatus.CONFLICT, ex.getMessage());
    }


    // ACCOUNT INACTIVE
    @ExceptionHandler(AccountInactiveException.class)
    public ResponseEntity<?> accountInactive(AccountInactiveException ex) {

        return response(HttpStatus.BAD_REQUEST, ex.getMessage());
    }


    // UNEXPECTED ERROR
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> unexpected() {

        return response(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unexpected internal error"
        );
    }


    // INTERNAL METHOD - RESPONSE
    private ResponseEntity<?> response(HttpStatus status, String message) {

        return ResponseEntity.status(status).body(
                Map.of(
                        "timestamp", LocalDateTime.now(),
                        "status", status.value(),
                        "error", message
                )
        );
    }

    // INVALID REQUEST BODY
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> invalidRequestBody(
            HttpMessageNotReadableException ex
    ) {

        return response(
                HttpStatus.BAD_REQUEST,
                "Invalid request body or unsupported transaction type"
        );
    }

}
