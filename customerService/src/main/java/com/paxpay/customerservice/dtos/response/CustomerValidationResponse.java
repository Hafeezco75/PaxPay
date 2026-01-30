package com.paxpay.customerservice.dtos.response;

import lombok.Data;
import lombok.ToString;

@ToString
@Data
public class CustomerValidationResponse {
    private Long customerId;
    private String message;

}
