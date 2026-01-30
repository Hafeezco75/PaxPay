package com.paxpay.customerservice.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRegistrationRequest {
    private Long customerId;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
}
