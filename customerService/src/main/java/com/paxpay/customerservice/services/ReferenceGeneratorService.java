package com.paxpay.customerservice.services;


import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class ReferenceGeneratorService {

    public String generatePaymentReference() {

        String timestamp = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String random = UUID.randomUUID()
                .toString().substring(0, 8).toUpperCase();
        return "REF" + timestamp + "-" + random;
    }
}
