package com.paxpay.messageServer.config;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
@Getter
@Setter
public class MessageNotificationSender {
    private String exchange;
    private String routingKey;
    private String host;
    private String userId;


    public Channel sendMessage(Channel channel) throws IOException {
        byte[] message = host.getBytes();
        channel.basicPublish(exchange, routingKey, new AMQP.BasicProperties().builder()
                        .contentType("text/plain")
                        .deliveryMode(2)
                        .priority(1)
                        .userId(userId)
                        .build(),
                message);
        return channel;
    }

    public Channel sendExpiration(Channel channel) throws IOException {
        byte[] messageExpiration = host.getBytes();
        channel.basicPublish(exchange, routingKey, new AMQP.BasicProperties().builder()
                        .expiration("680000")
                        .build(),
                messageExpiration);
        return channel;
    }

}
