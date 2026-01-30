package com.paxpay.walletService.exceptions;

public class InvalidWithdrawAmountException extends IllegalArgumentException {
    public InvalidWithdrawAmountException(String message) {
        super(message);
    }
}
