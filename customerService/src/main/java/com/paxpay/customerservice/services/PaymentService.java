package com.paxpay.customerservice.services;

import com.paxpay.customerservice.data.models.Customer;
import com.paxpay.customerservice.dtos.request.CustomerRegistrationRequest;
import com.paxpay.customerservice.dtos.request.CustomerValidationRequest;
import com.paxpay.customerservice.dtos.request.PaymentRequest;
import com.paxpay.customerservice.dtos.response.CustomerValidationResponse;
import com.paxpay.customerservice.dtos.response.UserPaymentResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public interface PaymentService {

    @Transactional
    UserPaymentResponse createPayment(PaymentRequest paymentRequest);

    CustomerValidationResponse validateCustomer(CustomerValidationRequest validationRequest);

    Customer registerCustomer(CustomerRegistrationRequest registrationRequest);
}
