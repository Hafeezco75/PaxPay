package com.paxpay.payment.dtos.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CustomerDto {
    @JsonDeserialize()
    private Long customerId;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
}
