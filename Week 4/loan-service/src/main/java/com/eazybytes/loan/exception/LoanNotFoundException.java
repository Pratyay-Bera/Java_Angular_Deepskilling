package com.eazybytes.loan.exception;

public class LoanNotFoundException extends RuntimeException {

    public LoanNotFoundException(String message) {
        super(message);
    }

    public LoanNotFoundException(Long customerId) {
        super("Loan not found with the given customerId: " + customerId);
    }

}
