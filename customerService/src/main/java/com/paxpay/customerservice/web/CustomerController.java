package com.paxpay.customerservice.web;

import com.paxpay.customerservice.dtos.request.CustomerValidationRequest;
import com.paxpay.customerservice.dtos.request.PaymentRequest;
import com.paxpay.customerservice.dtos.response.ApiResponse;
import com.paxpay.customerservice.dtos.response.CustomerValidationResponse;
import com.paxpay.customerservice.dtos.response.UserPaymentResponse;
import com.paxpay.customerservice.exceptions.CustomerNotFoundException;
import com.paxpay.customerservice.services.CustomerServiceClient;
import com.paxpay.customerservice.services.PaymentService;
import com.paxpay.payment.dtos.response.PaymentResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/customers")
@Slf4j
@AllArgsConstructor
public class CustomerController {

    private final CustomerServiceClient customerService;

    private final PaymentService paymentService;


    @PostMapping("/create-Payment")
    public ResponseEntity<?> createPayment(@RequestBody PaymentRequest createPaymentRequest) {
        UserPaymentResponse paymentResponse = paymentService.createPayment(createPaymentRequest);
        try {
            log.info("Payment created with id {}", paymentResponse.getPaymentId());
            return new ResponseEntity<>(paymentResponse, HttpStatus.CREATED);
        }catch (CustomerNotFoundException error) {
            log.error("Error while creating payment {}", paymentResponse);
            return new ResponseEntity<>(new ApiResponse(false, error.getMessage()), HttpStatus.BAD_GATEWAY);
        }
    }

    @GetMapping(path = "/validateCustomer")
    public PaymentResponse validatePayment(CustomerValidationRequest validationRequest) {
        CustomerValidationResponse validationResponse = paymentService.validateCustomer(validationRequest);
        log.info("Validating payment history of customer with{}", validationRequest.getCustomerId());
        return new PaymentResponse();
    }
}
