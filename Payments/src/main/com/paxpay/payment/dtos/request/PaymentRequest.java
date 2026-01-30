package com.paxpay.payment.dtos.request;

import com.paxpay.payment.data.models.PaymentType;
import com.paxpay.payment.data.models.PaymentStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentRequest {
    private Long customerId;
    private PaymentType paymentType;
    private PaymentStatus paymentStatus;


}
