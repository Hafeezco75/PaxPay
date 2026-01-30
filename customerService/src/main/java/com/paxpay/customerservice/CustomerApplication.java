package com.paxpay.customerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EnableFeignClients
@EntityScan(basePackages = {"com.paxpay.customerservice.data.models", "com.paxpay.payment.data.models"})
@EnableJpaRepositories(basePackages = {"com.paxpay.customerservice.data.repositories",
        "com.paxpay.payment.data.repositories"})
public class CustomerApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerApplication.class, args);
    }
}
