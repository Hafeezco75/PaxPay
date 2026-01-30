package com.paxpay.customerservice.data.models;

import com.paxpay.walletService.data.models.Transaction;
import com.paxpay.walletService.data.models.Wallet;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String message;
    @OneToOne
    private Wallet wallet;
    @OneToMany
    private List<Transaction> transactions;
}
