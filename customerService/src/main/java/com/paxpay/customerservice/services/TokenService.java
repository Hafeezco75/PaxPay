package com.paxpay.customerservice.services;

import com.paxpay.customerservice.config.UserToken;
import org.springframework.stereotype.Service;

@Service
public interface TokenService {


    UserToken validateToken(String token);

    UserToken rotateTokens(UserToken userToken);
}
