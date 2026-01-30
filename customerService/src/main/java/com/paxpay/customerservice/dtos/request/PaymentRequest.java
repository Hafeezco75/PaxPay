package com.paxpay.customerservice.dtos.request;

import com.paxpay.payment.data.models.CurrencyType;
import com.paxpay.payment.data.models.PaymentStatus;
import com.paxpay.payment.data.models.PaymentType;
import com.paxpay.payment.dtos.request.CustomerDto;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {
    private Long paymentId;
    private CustomerDto customerId;
    private String description;
    private String reference;
    private BigDecimal amount;
    @Enumerated(value = EnumType.STRING)
    private CurrencyType currency;
    @Enumerated(value = EnumType.STRING)
    private PaymentStatus status;
    @Enumerated(value = EnumType.STRING)
    private PaymentType paymentType;
    private LocalDate paymentDate;

}
