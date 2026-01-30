package com.paxpay.payment.listener;

import com.paxpay.payment.data.models.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentListener {

    private static final Logger log = LoggerFactory.getLogger(PaymentListener.class);

    @RabbitListener(queues = "${spring.rabbitmq.template.default-receive-queue}")
    public void receiveNotification(Payment payment) {
        log.info("Received payment {}", payment);

    }
}
