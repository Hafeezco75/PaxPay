package com.paxpay.walletService.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.sql.Connection;
import java.sql.SQLException;

@Configuration
public class ConnectionConfig {

    @Bean
    public Connection getConnection(Connection connection) throws SQLException {
        return connection;
    }
}
