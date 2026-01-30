package com.paxpay.customerservice.services;
import com.paxpay.customerservice.data.models.Customer;
import com.paxpay.customerservice.dtos.request.CustomerRegistrationRequest;
import com.paxpay.customerservice.dtos.request.CustomerValidationRequest;
import com.paxpay.customerservice.dtos.request.PaymentRequest;
import com.paxpay.customerservice.dtos.response.UserPaymentResponse;
import com.paxpay.customerservice.exceptions.CustomerNotFoundException;
import com.paxpay.customerservice.exceptions.DuplicatePaymentProcessException;
import com.paxpay.payment.data.models.CurrencyType;
import com.paxpay.payment.data.models.PaymentStatus;
import com.paxpay.payment.data.models.PaymentType;
import com.paxpay.payment.dtos.request.CustomerDto;


import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.*;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@SpringBootTest
@ActiveProfiles("test")
public class PaymentServiceImplTest {

    @MockitoBean
    private CustomerServiceClient serviceClient;

    @Autowired
    private PaymentService paymentService;

    @Test
    public void testThatCustomerCanBeRegistered(){
        CustomerRegistrationRequest registrationRequest = new CustomerRegistrationRequest();
        registrationRequest.setFirstName("John");
        registrationRequest.setLastName("Doe");
        registrationRequest.setEmail("john@doe.com");
        registrationRequest.setCustomerId(2L);
        registrationRequest.setUsername("John214");
        Customer response = paymentService.registerCustomer(registrationRequest);
        assertNotNull(response);
        assertThat(response.getMessage()).isEqualTo("Customer successfully registered with id " + response.getCustomerId());
        assertThat(response.getCustomerId()).isEqualTo(response.getCustomerId());
    }

    @Test
    public void testThatUserCanCreatePayment() {
        CustomerDto mockCustomer = new CustomerDto();
        mockCustomer.setCustomerId(2L);

        when(serviceClient.getCustomer(2L))
                .thenReturn(mockCustomer);

        PaymentRequest paymentRequest = getPaymentRequest();
        CustomerValidationRequest validationRequest = new CustomerValidationRequest();
        validationRequest.setCustomerId(CustomerDto.builder().customerId(1L).build());
        validationRequest.setEmail("619sdf@gmail.com");
        UserPaymentResponse userPaymentResponse = paymentService.createPayment(paymentRequest);
        assertNotNull(userPaymentResponse);
        assertNotNull(userPaymentResponse.getPaymentId());
        assertThat(userPaymentResponse.getMessage()).isEqualTo("Successfully created payment with id " + paymentRequest.getPaymentId());
        assertThat(userPaymentResponse.getStatus()).isEqualTo(PaymentStatus.SUCCESSFUL.toString());
    }

    private static PaymentRequest getPaymentRequest() {
        ModelMapper mapper = new ModelMapper();
        PaymentRequest paymentRequest = new PaymentRequest();

        paymentRequest.setPaymentId(1L);
        paymentRequest.setCustomerId(CustomerDto.builder().customerId(3L).build());
        paymentRequest.setAmount(BigDecimal.valueOf(50000));
        paymentRequest.setCurrency(CurrencyType.NGN);
        paymentRequest.setPaymentType(PaymentType.INVESTMENT);
        paymentRequest.setStatus(PaymentStatus.IN_PROGRESS);
        paymentRequest.setPaymentDate(LocalDate.now());
        paymentRequest.setReference(paymentRequest.getReference());
        paymentRequest.setDescription("Payment for NEPA Bills");

        return paymentRequest;
    }

    @Test
    public void testThatPaymentCannotBeCreatedIfUserDoesNotExist() {
        PaymentRequest paymentRequest = getPaymentRequest();
        paymentRequest.setPaymentId(3L);

        when(serviceClient.getCustomer(3L))
        .thenReturn(null);

        assertThrows(CustomerNotFoundException.class, ()->
            paymentService.createPayment(paymentRequest)
        );
    }


    private static CustomerRegistrationRequest registerCustomer() {
        CustomerRegistrationRequest registrationRequest = new CustomerRegistrationRequest();
        registrationRequest.setCustomerId(3L);
        registrationRequest.setEmail("Bellasdf@gmail.com");
        registrationRequest.setFirstName("Bella");
        registrationRequest.setLastName("Shmurda");
        registrationRequest.setUsername("Bello239");
        return registrationRequest;
    }

    @Test
    public void testThatPaymentCannotBeCreatedSimultaneouslyBySameUser() throws Exception {
        ModelMapper mapper = new ModelMapper();
        PaymentRequest paymentRequest = getPaymentRequest();

        try (ExecutorService executorService = Executors.newFixedThreadPool(2)) {
            CyclicBarrier barrier = new CyclicBarrier(2);
            CountDownLatch latch = new CountDownLatch(1);

            Callable<UserPaymentResponse> task = () -> {
                barrier.await();
                return paymentService.createPayment(paymentRequest);
            };

            Future<UserPaymentResponse> result = executorService.submit(task);
            Future<UserPaymentResponse> newResult = executorService.submit(task);

            latch.countDown();

            int success = 0;
            int failure = 0;

            for (Future<UserPaymentResponse> future : List.of(result, newResult)) {
                try {
                    future.get(5, TimeUnit.SECONDS);
                    success++;
                } catch (ExecutionException exception) {
                    failure++;
                    Throwable cause = exception.getCause();
                    assertInstanceOf(DuplicatePaymentProcessException.class, cause);
                }
            }

            assertEquals(1, success);
            assertEquals(1, failure);

            executorService.shutdown();
        }
    }

    @Test
    public void testThatPaymentMustNotBeDelayedWhenProcessed() {
        PaymentRequest paymentRequest = getPaymentRequest();


    }


}