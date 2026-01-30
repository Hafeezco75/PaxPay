package com.paxpay.customerservice.services;

import com.paxpay.customerservice.data.models.Customer;
import com.paxpay.customerservice.data.repositories.CustomerRepository;
import com.paxpay.customerservice.exceptions.CustomerNotFoundException;
import com.paxpay.walletService.data.models.Wallet;
import com.paxpay.walletService.dtos.request.DepositRequest;
import com.paxpay.walletService.dtos.request.TransactionRequest;
import com.paxpay.walletService.dtos.request.WalletDepositRequest;
import com.paxpay.walletService.dtos.response.DepositResponse;
import com.paxpay.walletService.dtos.response.WalletDepositResponse;
import com.paxpay.walletService.services.TransactionService;
import com.paxpay.walletService.services.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements WalletCustomerService {

    private final WalletService walletService;
    private final CustomerRepository customerRepository;
    private final TransactionService transactionService;


    @Override
    public DepositResponse deposit(DepositRequest depositRequest) {
        Customer customer = getCustomerFor(depositRequest);
        Wallet wallet = customer.getWallet();
        WalletDepositRequest walletDepositRequest = createWalletDepositRequest(depositRequest, wallet);
        WalletDepositResponse walletDepositResponse = walletService.deposit(walletDepositRequest);
        return initiateCustomerDepositResponse(depositRequest, walletDepositResponse, wallet);
    }

    private Customer getCustomerFor(DepositRequest depositRequest) {
        Customer customer;
        customer = customerRepository.findById(depositRequest.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException
                        (String.format("Customer with id %d not found", depositRequest.getCustomerId())));
        return customer;
    }

    private WalletDepositRequest createWalletDepositRequest(DepositRequest depositRequest, Wallet wallet) {
        WalletDepositRequest walletDepositRequest = new WalletDepositRequest();
        walletDepositRequest.setId(wallet.getWalletId());
        walletDepositRequest.setAmount(depositRequest.getAmount());
        return walletDepositRequest;
    }

    private DepositResponse initiateCustomerDepositResponse(DepositRequest depositRequest, WalletDepositResponse walletDepositResponse, Wallet wallet) {
        DepositResponse depositResponse = new DepositResponse();
        depositResponse.setStatus(depositRequest.getStatus());
        TransactionRequest transactionRequest = createTransactionRequest(depositRequest, walletDepositResponse, wallet);
        transactionService.createTransaction(transactionRequest);
        return depositResponse;
    }

    private static TransactionRequest createTransactionRequest(DepositRequest depositRequest, WalletDepositResponse depositResponse, Wallet wallet) {
        TransactionRequest transactionRequest = new TransactionRequest();
        transactionRequest.setSenderAccountNumber(depositRequest.getSenderAccountNumber());
        transactionRequest.setAmount(depositRequest.getAmount());
        transactionRequest.setRecipientAccountNumber(wallet.getAccountNumber());
        transactionRequest.setTransactionDate(LocalDate.now());
        transactionRequest.setDescription(depositRequest.getDescription());
        transactionRequest.setStatus(depositResponse.getStatus().toString());
        return transactionRequest;
    }


}
