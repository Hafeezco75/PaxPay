package com.paxpay.walletService.web;

import com.paxpay.walletService.data.models.Wallet;
import com.paxpay.walletService.dtos.request.TransactionRequest;
import com.paxpay.walletService.dtos.response.TransactionResponse;
import com.paxpay.walletService.services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/v1")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/create-transaction")
    public ResponseEntity<?> createTransaction(@RequestBody TransactionRequest transactionRequest) {
        try {
            TransactionResponse transactionResponse = transactionService.createTransaction(transactionRequest);
            return new ResponseEntity<>(transactionResponse, HttpStatus.CREATED);
        } catch (Exception exception) {
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/withdraw-funds")
    public ResponseEntity<BigDecimal> withdrawFunds(BigDecimal amount, BigDecimal balance, Wallet wallet) {
        try {
            BigDecimal result = transactionService.withdrawFunds(amount, balance, wallet);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception exception) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    @PostMapping("/deposit")
    public ResponseEntity<BigDecimal> depositFunds(BigDecimal amount, BigDecimal balance, Wallet wallet) {
        try {
            BigDecimal result = transactionService.depositFunds(amount, balance, wallet);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception exception) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    @PostMapping("/transfer-funds")
    public ResponseEntity<BigDecimal> transferFunds(BigDecimal amount, BigDecimal balance, BigDecimal recipientBalance,  Wallet wallet) {
        try {
            BigDecimal response = transactionService.transferFunds(amount, balance, recipientBalance, wallet);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception exception) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


}
