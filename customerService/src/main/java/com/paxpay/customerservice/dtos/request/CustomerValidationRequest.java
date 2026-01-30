package com.paxpay.customerservice.dtos.request;

import com.paxpay.payment.dtos.request.CustomerDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerValidationRequest {
    private CustomerDto customerId;
    private String email;
}
