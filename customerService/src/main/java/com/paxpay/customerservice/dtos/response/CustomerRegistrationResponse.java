package com.paxpay.customerservice.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRegistrationResponse {
    private Long customerId;
    private String username;
    private String message;
}
