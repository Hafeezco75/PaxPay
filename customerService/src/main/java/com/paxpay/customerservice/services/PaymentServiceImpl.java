package com.paxpay.customerservice.services;

import com.paxpay.customerservice.data.models.Customer;
import com.paxpay.payment.data.models.PaymentStatus;
import com.paxpay.customerservice.data.repositories.CustomerRepository;
import com.paxpay.customerservice.dtos.request.CustomerRegistrationRequest;
import com.paxpay.customerservice.dtos.request.CustomerValidationRequest;
import com.paxpay.customerservice.dtos.request.PaymentRequest;
import com.paxpay.customerservice.dtos.response.CustomerValidationResponse;
import com.paxpay.customerservice.dtos.response.UserPaymentResponse;
import com.paxpay.customerservice.exceptions.CustomerNotFoundException;
import com.paxpay.customerservice.exceptions.DuplicatePaymentProcessException;
import com.paxpay.payment.data.models.Payment;
import com.paxpay.payment.data.repositories.PaymentRepository;
import com.paxpay.payment.dtos.request.CustomerDto;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final CustomerRepository customerRepository;
    private final PaymentRepository paymentRepository;
    private final ReferenceGeneratorService referenceGenerator;

    private final CustomerServiceClient customerClient;


    @Override
    @Transactional
    public UserPaymentResponse createPayment(PaymentRequest paymentRequest) {

        Optional<Payment> checkPayment = paymentRepository
                .findByCustomerIdAndStatus(
                        paymentRequest.getCustomerId().getCustomerId(),
                        PaymentStatus.IN_PROGRESS);

        if(checkPayment.isPresent()) {
            throw new DuplicatePaymentProcessException(
                    "User has a payment being processed currently.");
        }

        try {
            CustomerDto customerDto = paymentRequest.getCustomerId();
            Long customerId = customerDto.getCustomerId();

            CustomerDto customer = customerClient.getCustomer(customerId);

            CustomerRegistrationRequest registrationRequest = CustomerRegistrationRequest.builder()
                    .customerId(customerId)
                    .email(paymentRequest.getCustomerId().getEmail())
                    .firstName(paymentRequest.getCustomerId().getFirstName())
                    .lastName(paymentRequest.getCustomerId().getLastName())
                    .build();
            Payment payment = new Payment();

            registerCustomer(registrationRequest);

            payment.setCustomerId(paymentRequest.getCustomerId().getCustomerId());
            payment.setAmount(paymentRequest.getAmount());
            payment.setCurrency(paymentRequest.getCurrency());
            payment.setReference(referenceGenerator.generatePaymentReference());
            payment.setStatus(paymentRequest.getStatus());
            payment.setDescription(paymentRequest.getDescription());
            payment.setPaymentType(paymentRequest.getPaymentType());
            payment.setPaymentDate(paymentRequest.getPaymentDate());
            paymentRepository.save(payment);

            UserPaymentResponse paymentResponse = new UserPaymentResponse();
            paymentResponse.setPaymentId(payment.getPaymentId());
            paymentResponse.setCustomerId(paymentRequest.getCustomerId().getCustomerId());
            paymentResponse.setStatus(PaymentStatus.SUCCESSFUL.toString());
            paymentResponse.setMessage("Successfully created payment with id " + payment.getPaymentId());

            return paymentResponse;
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicatePaymentProcessException("Duplicate payment cannot be done");
        }
    }

    @Override
    public CustomerValidationResponse validateCustomer(CustomerValidationRequest validationRequest) {
        ModelMapper mapper = new ModelMapper();
        CustomerDto getCustomer = validationRequest.getCustomerId();
        Long customerId = getCustomer.getCustomerId();

        //CustomerDto customer = customerClient.getCustomer(customerId);

        if(getCustomer.getCustomerId() == null) {
            throw new CustomerNotFoundException("Customer wth id " + customerId + " not found");
        }

        CustomerDto getUser = customerClient.getCustomer(customerId);

        if(getUser == null) {
            throw new CustomerNotFoundException
                    ("Customer wth id " + customerId + " not found");
        }

        return mapper.map(getUser, CustomerValidationResponse.class);
    }

    @Override
    public Customer registerCustomer(CustomerRegistrationRequest registrationRequest) {
        Customer getCustomer;
        getCustomer = customerRepository.findByUsername(registrationRequest.getUsername())
                .orElseGet(() -> {

            Customer customer = new Customer();
            customer.setUsername(registrationRequest.getUsername());
            customer.setFirstName(registrationRequest.getFirstName());
            customer.setLastName(registrationRequest.getLastName());
            customer.setEmail(registrationRequest.getEmail());
            return customerRepository.save(customer);
                });

        getCustomer.setMessage("Customer successfully registered with id " + getCustomer.getCustomerId());
        return getCustomer;
    }

}
