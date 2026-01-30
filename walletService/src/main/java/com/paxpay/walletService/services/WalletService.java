package com.paxpay.walletService.services;

import com.paxpay.walletService.dtos.request.WalletDepositRequest;
import com.paxpay.walletService.dtos.response.WalletDepositResponse;
import org.springframework.stereotype.Service;

@Service
public interface WalletService {


    WalletDepositResponse deposit(WalletDepositRequest depositRequest);
}
