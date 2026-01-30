package com.paxpay.walletService.exceptions;

public class InsufficientDepositAmountException extends RuntimeException {
    public InsufficientDepositAmountException(String message) {
        super(message);
    }
}
