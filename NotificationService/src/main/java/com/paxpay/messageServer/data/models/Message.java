package com.paxpay.messageServer.data.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Message {

    private String content;
    private String body;
}
