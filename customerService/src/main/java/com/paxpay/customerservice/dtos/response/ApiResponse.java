package com.paxpay.customerservice.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@ToString
@Data
@AllArgsConstructor
public class ApiResponse {
    private boolean success;
    private Object userResponse;
}
