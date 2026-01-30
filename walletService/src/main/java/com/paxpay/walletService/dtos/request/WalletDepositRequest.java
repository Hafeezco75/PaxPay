package com.paxpay.walletService.dtos.request;

import com.paxpay.walletService.data.models.TransactionStatus;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WalletDepositRequest {
    private Long id;
    private BigDecimal amount;
    private String currency;
    private TransactionStatus status;


}
