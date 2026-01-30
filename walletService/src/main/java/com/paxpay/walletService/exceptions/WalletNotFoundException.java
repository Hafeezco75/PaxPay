package com.paxpay.walletService.exceptions;

public class WalletNotFoundException extends IllegalArgumentException {
    public WalletNotFoundException(String message) {
        super(message);
    }
}
