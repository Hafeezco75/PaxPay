package com.paxpay.walletService.services;

import com.paxpay.walletService.data.models.Wallet;
import com.paxpay.walletService.dtos.request.ReverseTransactionRequest;
import com.paxpay.walletService.dtos.request.TransactionRequest;
import com.paxpay.walletService.dtos.response.ReverseTransactionResponse;
import com.paxpay.walletService.dtos.response.TransactionResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.SQLException;

@Service
public interface TransactionService {


    BigDecimal depositFunds(BigDecimal amount, BigDecimal balance, Wallet wallet);

    BigDecimal withdrawFunds(BigDecimal amount, BigDecimal balance, Wallet wallet);

    @Transactional
    BigDecimal transferFunds(BigDecimal amount, BigDecimal balance, BigDecimal recipientBalance, Wallet wallet);

    TransactionResponse createTransaction(TransactionRequest transactionRequest);

    TransactionResponse getTransactionBy(TransactionRequest transactionRequest);


    @Transactional
    ReverseTransactionResponse reverseTransaction(ReverseTransactionRequest reverseRequest) throws SQLException;
}
