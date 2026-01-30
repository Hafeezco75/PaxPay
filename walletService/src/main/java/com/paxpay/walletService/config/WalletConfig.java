package com.paxpay.walletService.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WalletConfig {


    @Bean
    public ModelMapper mapper() {
        return new ModelMapper();
    }
}
