package com.paxpay.customerservice.dtos.response;


import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class UserPaymentResponse {
    private Long paymentId;
    private Long customerId;
    private String status;
    private String message;
}
