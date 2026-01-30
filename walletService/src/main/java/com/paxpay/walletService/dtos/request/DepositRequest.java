package com.paxpay.walletService.dtos.request;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class DepositRequest {
    private Long customerId;
    private String status;
    private BigDecimal amount;
    private String senderAccountNumber;
    private String recipientAccountNumber;
    private LocalDate transactionDate;
    private String description;
}
