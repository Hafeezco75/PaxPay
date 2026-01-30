package com.paxpay.walletService.dtos.request;

import com.paxpay.walletService.data.models.Wallet;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ReverseTransactionRequest {
    private Long id;
    private Wallet wallet;
    private String senderAccountNumber;
    private String recipientAccountNumber;
    private BigDecimal amount;
    private LocalDate transactionDate;
    private String status;
    private String description;
}
