package com.eazybytes.account.exception;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(String message) {
        super(message);
    }

    public AccountNotFoundException(Long customerId) {
        super("Account not found with the given customerId: " + customerId);
    }

}