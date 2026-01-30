package com.paxpay.walletService.services;

import com.paxpay.walletService.data.models.Transaction;
import com.paxpay.walletService.data.models.TransactionStatus;
import com.paxpay.walletService.data.models.Wallet;
import com.paxpay.walletService.data.repositories.TransactionRepository;
import com.paxpay.walletService.data.repositories.WalletRepository;
import com.paxpay.walletService.dtos.request.ReverseTransactionRequest;
import com.paxpay.walletService.dtos.request.TransactionRequest;
import com.paxpay.walletService.dtos.response.ReverseTransactionResponse;
import com.paxpay.walletService.dtos.response.TransactionResponse;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class TransactionServiceImplTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    public void testThatTransactionCanBeCreated() {
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.TEN);
        wallet.setAccountNumber("2105324522");

        Wallet savedWallet = walletRepository.save(wallet);

        TransactionRequest transactionRequest = new TransactionRequest();
        transactionRequest.setWallet(savedWallet);
        transactionRequest.setSenderAccountNumber("2105324522");
        transactionRequest.setRecipientAccountNumber("2435678901");
        transactionRequest.setStatus(TransactionStatus.PENDING.toString());
        TransactionResponse transactionResponse = transactionService.createTransaction(transactionRequest);
        assertNotNull(transactionResponse);
        assertThat(transactionResponse.getStatus()).isEqualTo(TransactionStatus.PENDING.toString());
    }

    @Test
    public void testThatTransactionCanBeReversed() {
        Wallet wallet = new Wallet();
        wallet.setBalance(new BigDecimal("1000"));
        wallet.setAccountNumber("2105324522");
        Wallet safeWallet = walletRepository.save(wallet);

        Wallet recipientWallet = new Wallet();
        recipientWallet.setBalance(new BigDecimal("1500"));
        wallet.setAccountNumber("2435678901");
        Wallet safeRecipientWallet = walletRepository.save(recipientWallet);

        Transaction transactionRequest = new Transaction();
        transactionRequest.setSender("2105324522");
        transactionRequest.setRecipient("2435678901");
        transactionRequest.setStatus(TransactionStatus.REVERSED.toString());
        Transaction savedTransaction = transactionRepository.save(transactionRequest);

        ReverseTransactionRequest reverseTransactionRequest = new ReverseTransactionRequest();
        reverseTransactionRequest.setWallet(safeWallet);
        reverseTransactionRequest.setWallet(safeRecipientWallet);
        reverseTransactionRequest.setId(savedTransaction.getId());
        reverseTransactionRequest.setSenderAccountNumber(safeWallet.getAccountNumber());
        reverseTransactionRequest.setRecipientAccountNumber(safeRecipientWallet.getAccountNumber());
        reverseTransactionRequest.setAmount(safeWallet.getBalance().add(safeRecipientWallet.getBalance()));
        reverseTransactionRequest.setTransactionDate(LocalDate.now());
        ReverseTransactionResponse reverseResponse = transactionService.reverseTransaction(reverseTransactionRequest);
        assertNotNull(reverseResponse);
        assertThat(reverseResponse.getStatus()).isEqualTo(TransactionStatus.REVERSED.toString());
    }

    @Test
    public void testThatWalletCanBeFundedOnlyWithPositiveAmount() {
        Wallet wallet = new Wallet();
        wallet.setBalance(new BigDecimal("1000"));
        wallet.setAccountNumber("2105324522");
        Wallet safeWallet = walletRepository.save(wallet);

        BigDecimal result = transactionService.depositFunds(new BigDecimal("1000"), safeWallet.getBalance(), safeWallet);
        assertNotNull(result);
        assertThat(wallet.getBalance()).isEqualTo(new BigDecimal("1000"));
        assertThat(result).isEqualTo(new BigDecimal("2000"));
    }

    @Test
    public void testThatWithdrawnAmountMustBePositiveAndLessThanBalance() {
        Wallet wallet = new Wallet();
        wallet.setBalance(new BigDecimal("3000"));
        wallet.setAccountNumber("2105324509");
        Wallet safeWallet = walletRepository.save(wallet);

        BigDecimal depositResult = transactionService.withdrawFunds(new BigDecimal("2000"), safeWallet.getBalance(), safeWallet);
        assertNotNull(depositResult);
        assertThat(wallet.getBalance()).isEqualTo(new BigDecimal("3000"));
        assertThat(depositResult).isEqualTo(new BigDecimal("1000"));
    }

    @Test
    public void testThatWithdrawnAmountCannotBeNegative() {
        Wallet wallet = new Wallet();
        wallet.setBalance(new BigDecimal("4000"));
        wallet.setAccountNumber("2105324321");
        Wallet safeWallet = walletRepository.save(wallet);

        BigDecimal withdrawResult = transactionService.withdrawFunds(new BigDecimal("-1000"), safeWallet.getBalance(), safeWallet);
        assertNotNull(withdrawResult);
        assertThat(wallet.getBalance()).isEqualTo(new BigDecimal("4000"));
        assertThat(withdrawResult).isEqualTo(new BigDecimal("4000"));
    }

    @Test
    public void testThatTransferCanBeCreated() {
        Wallet wallet = new Wallet();
        wallet.setBalance(new BigDecimal("1000"));
        wallet.setAccountNumber("2105324522");
        Wallet safeWallet = walletRepository.save(wallet);

        Wallet recipientWallet = new Wallet();
        recipientWallet.setBalance(new BigDecimal("2000"));
        recipientWallet.setAccountNumber("2035436543");
        Wallet safeRecipientWallet = walletRepository.save(recipientWallet);

        BigDecimal result = transactionService.transferFunds(new BigDecimal("1000"), safeWallet.getBalance(), safeRecipientWallet.getBalance(), safeRecipientWallet);
        assertNotNull(result);
        assertThat(safeRecipientWallet.getBalance()).isEqualTo(new BigDecimal("2000"));
        assertThat(result).isEqualTo(new BigDecimal("3000.00"));
    }

    @Test
    public void testThatTransactionAutomaticallyReverseIfSystemIsDown() {
        Wallet wallet = new Wallet();


    }




}
