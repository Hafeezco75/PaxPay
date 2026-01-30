package com.paxpay.walletService.data.repositories;

import com.paxpay.walletService.data.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TransactionRepository extends JpaRepository<Transaction, Long> {


}
