package com.paxpay.customerservice.exceptions;

public class DuplicatePaymentProcessException extends IllegalStateException {
    public DuplicatePaymentProcessException(String message) {
        super(message);
    }
}
