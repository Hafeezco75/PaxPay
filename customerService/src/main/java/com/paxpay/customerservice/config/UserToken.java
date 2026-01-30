package com.paxpay.customerservice.config;

import com.paxpay.customerservice.data.models.RevocationStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class UserToken {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long tokenId;
    private LocalDate issueTime;
    private String accessToken;
    private String refreshToken;
    private RevocationStatus revocationStatus;
}
