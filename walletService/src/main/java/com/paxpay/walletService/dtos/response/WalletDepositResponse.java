package com.paxpay.walletService.dtos.response;

import com.paxpay.walletService.data.models.TransactionStatus;
import lombok.Data;

@Data
public class WalletDepositResponse {
    private TransactionStatus status;

}
