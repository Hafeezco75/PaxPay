package com.paxpay.messageServer.web;

import com.paxpay.messageServer.data.models.Message;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/v1/api")
public class NotificationController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${spring.rabbitmq.template.exchange}")
    private String exchange;

    @Value("${spring.rabbitmq.template.routing-key}")
    private String routingKey;

    @PostMapping("/send-notification")
    public String sendNotification(@RequestBody Map<String, String> messageBody){
        String content = messageBody.get("content");
        String sender = messageBody.get("body");

        Message messageSender = new Message(content, sender);
        rabbitTemplate.convertAndSend(exchange, routingKey, messageSender);

        return "Message sent and processed successfully";
    }

}
