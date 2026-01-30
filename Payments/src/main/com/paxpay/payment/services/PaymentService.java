package com.paxpay.payment.services;

import com.paxpay.payment.data.models.Payment;
import com.paxpay.payment.data.repositories.PaymentRepository;
import com.paxpay.payment.data.models.PaymentType;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@AllArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

}
