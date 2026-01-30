package com.paxpay.payment.web;

import com.paxpay.payment.dtos.response.PaymentResponse;
import com.paxpay.payment.services.PaymentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("api/v1/payments")
@AllArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

//    @GetMapping(path = "{customerId}")
//    public PaymentResponse validatePayment(@PathVariable("customerId") Long customerID){
//        boolean isValidCustomer = paymentService.validateCustomer(customerID);
//        log.info("Validating payment history of customer with" + customerID);
//        return new PaymentResponse(isValidCustomer);
//    }
}
