package com.paxpay.walletService.data.repositories;

import com.paxpay.walletService.data.models.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;


public interface WalletRepository extends JpaRepository<Wallet, Long> {


}
