package com.paxpay.customerservice.services;

import com.paxpay.payment.dtos.request.CustomerDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerServiceClient {

    @GetMapping("/api/v1/customers/{customerId}")
    CustomerDto getCustomer(@PathVariable("customerId") Long customerId);



//        PaymentResponse forObject = .getForObject(
//                "http://localhost:8080/payment/check-payment",
//                PaymentResponse.class,
//                customer.getCustomerId()
//        );
//        if (forObject.isValidCustomer()) {
//            throw new IllegalStateException("Customer is invalid");
//        }
//    }
}
