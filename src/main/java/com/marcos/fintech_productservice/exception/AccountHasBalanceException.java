package com.marcos.fintech_productservice.exception;

public class AccountHasBalanceException extends RuntimeException {

    public AccountHasBalanceException(String message) {

        super(message);
    }

}
