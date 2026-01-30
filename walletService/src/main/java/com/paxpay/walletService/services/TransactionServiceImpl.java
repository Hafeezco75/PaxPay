package com.paxpay.walletService.services;

import com.paxpay.walletService.data.models.Transaction;
import com.paxpay.walletService.data.models.Wallet;
import com.paxpay.walletService.data.repositories.TransactionRepository;
import com.paxpay.walletService.data.repositories.WalletRepository;
import com.paxpay.walletService.dtos.request.ReverseTransactionRequest;
import com.paxpay.walletService.dtos.request.TransactionRequest;
import com.paxpay.walletService.dtos.response.ReverseTransactionResponse;
import com.paxpay.walletService.dtos.response.TransactionResponse;
import com.paxpay.walletService.dtos.response.WalletDepositResponse;
import com.paxpay.walletService.exceptions.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.*;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private static final Logger log = LoggerFactory.getLogger(TransactionServiceImpl.class);
    private final TransactionRepository transactionRepository;
    private final ModelMapper mapper;

    private final WalletRepository walletRepository;

    @Autowired
    private Connection database;

    @Override
    @Transactional
    public BigDecimal depositFunds(BigDecimal amount, BigDecimal balance, Wallet wallet) {
        Wallet fundWallet = walletRepository.findById(wallet.getWalletId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id does not exist", wallet.getWalletId()
                        )));

        if(amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new InsufficientDepositAmountException("Amount to deposit must be greater than zero");
        }
        else {
            fundWallet.setBalance(fundWallet.getBalance().add(amount));
            return wallet.getBalance().add(amount);
        }
    }

    @Override
    @Transactional
    public BigDecimal withdrawFunds(BigDecimal amount, BigDecimal balance, Wallet wallet) {
        Wallet fundWallet = walletRepository.findById(wallet.getWalletId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id does not exist", wallet.getWalletId()
                        )));

        if (balance.compareTo(amount) <= 0) {
            throw new InsufficientBalanceException("Insufficient funds, amount to withdraw is greater than balance");
        } else if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidWithdrawAmountException("Invalid amount to withdraw, please input valid amount");
        } else {
            fundWallet.setBalance(fundWallet.getBalance().subtract(amount));
            return wallet.getBalance().subtract(amount);
        }
    }

    @Override
    @Transactional
    public BigDecimal transferFunds(BigDecimal amount, BigDecimal balance, BigDecimal recipientBalance, Wallet wallet) {
        Wallet fundWallet = walletRepository.findById(wallet.getWalletId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id does not exist", wallet.getWalletId()
                        )));

        Wallet recipientWallet = walletRepository.findById(wallet.getWalletId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id does not exist", wallet.getWalletId()
                        )));

        BigDecimal results = withdrawFunds(amount, fundWallet.getBalance(), fundWallet);
        BigDecimal response = depositFunds(results.add(amount), recipientWallet.getBalance(), recipientWallet);

        mapper.map(results, response);
        return recipientWallet.getBalance().add(amount);
    }

    @Override
    @Transactional
    public TransactionResponse createTransaction(TransactionRequest transactionRequest) {
        Wallet wallet = walletRepository.findById(transactionRequest.getWallet().getWalletId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id not found",
                                transactionRequest.getWallet().getWalletId()
                        )));

        mapper.map(wallet, TransactionResponse.class);

        Transaction transaction = new Transaction();
        transaction.setSender(transactionRequest.getSenderAccountNumber());
        transaction.setRecipient(transactionRequest.getRecipientAccountNumber());
        transactionRepository.save(transaction);
        TransactionResponse transactionResponse = new TransactionResponse();
        transactionResponse.setStatus(transactionRequest.getStatus());
        mapper.map(transaction, transactionResponse);
        return transactionResponse;
    }

    @Override
    public TransactionResponse getTransactionBy(TransactionRequest transactionRequest) {
        TransactionResponse transactionResponse = new TransactionResponse();
        transactionRequest.getId();
        mapper.map(transactionRequest, transactionResponse);
        return transactionResponse;
    }


    private WalletDepositResponse getUserByWallet(Wallet wallet) {
        Wallet getWallet = walletRepository.findById(wallet.getWalletId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id %d not found", wallet.getWalletId()
                        )));
        return mapper.map(getWallet, WalletDepositResponse.class);
    }

    @Override
    @Transactional
    public ReverseTransactionResponse reverseTransaction(ReverseTransactionRequest reverseRequest) throws SQLException {
        ReverseTransactionResponse reverseTransactionResponse = new ReverseTransactionResponse();

        Wallet wallet = walletRepository.findById(reverseRequest.getWallet().getWalletId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id not found",
                                reverseRequest.getWallet().getWalletId()
                        )));

        Transaction transaction = transactionRepository.findById(reverseRequest.getId())
                .orElseThrow(() -> new TransactionNotFoundException(String.format("Transaction with id %s not found", reverseRequest.getId())
                ));

        if (transaction.getId().equals(reverseRequest.getId())) {
            database.commit();
            reverseTransactionResponse.setStatus(reverseRequest.getStatus());
            wallet.setAccountNumber(reverseRequest.getRecipientAccountNumber());
            wallet.setBalance(reverseRequest.getAmount().add(wallet.getBalance()));
            wallet.setAccountNumber(reverseRequest.getSenderAccountNumber());
            database.rollback();
        } else {
            log.error("Transaction reverse cannot be completed due to invalid transaction_id");
        }

        return mapper.map(transaction, ReverseTransactionResponse.class);
    }

}
