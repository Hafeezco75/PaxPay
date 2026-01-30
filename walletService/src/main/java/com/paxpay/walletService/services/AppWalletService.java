package com.paxpay.walletService.services;

import com.paxpay.walletService.data.models.Wallet;
import com.paxpay.walletService.data.repositories.WalletRepository;
import com.paxpay.walletService.dtos.request.WalletDepositRequest;
import com.paxpay.walletService.dtos.response.WalletDepositResponse;
import com.paxpay.walletService.exceptions.WalletNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppWalletService implements WalletService {

    private final WalletRepository walletRepository;


    @Override
    public WalletDepositResponse deposit(WalletDepositRequest depositRequest) {
        Wallet wallet = walletRepository.findById(depositRequest.getId())
                .orElseThrow(() -> new WalletNotFoundException(
                        String.format("Wallet with id %s not found", depositRequest.getId())));

        wallet.setBalance(wallet.getBalance().add(depositRequest.getAmount()));
        walletRepository.save(wallet);
        WalletDepositResponse walletDepositResponse = new WalletDepositResponse();
        walletDepositResponse.setStatus(depositRequest.getStatus());
        return walletDepositResponse;
    }
}
