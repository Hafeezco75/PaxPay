package com.paxpay.customerservice.services;

import com.paxpay.walletService.dtos.request.DepositRequest;
import com.paxpay.walletService.dtos.response.DepositResponse;
import org.springframework.stereotype.Service;

@Service
public interface WalletCustomerService {


    DepositResponse deposit(DepositRequest depositRequest);
}
