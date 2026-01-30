package com.paxpay.messageServer.config;

import com.rabbitmq.client.*;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
public class MessageNotificationReceiver {
    boolean autoAck = false;
    String queueName;


    public void receiveMessage(Channel channel) throws IOException {
        channel.basicConsume(queueName, autoAck, "myConsumerTag",
                new DefaultConsumer(channel) {
                @Override
                public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
                    String routingKey = envelope.getRoutingKey();
                    String contentType = properties.getContentType();
                    long deliveryTag = envelope.getDeliveryTag();
                    channel.basicAck(deliveryTag, autoAck);
                }
        });
    }

    public void addListener(Channel channel) {
        channel.addReturnListener(new ReturnListener() {
            @Override
            public void handleReturn(int replyCode, String replyText,
                                     String exchange, String routingKey,
                                     AMQP.BasicProperties basicProperties, byte[] bytes)
                    throws IOException {
                channel.basicAck(replyCode, autoAck);
            }
        });
    }

    public void shutdownCompleted(ShutdownSignalException cause) {
        if (cause.isHardError()) {
            Connection connect = (Connection)cause.getReference();
            if (!cause.isInitiatedByApplication()) {
                Method reason = cause.getReason();
            }
        } else {
            Channel channel = (Channel)cause.getReference();
        }
    }

    public void validMessageMethod(Channel channel) {
        try {
            channel.basicQos(1);
        } catch (ShutdownSignalException signalException) {
            shutdownCompleted(signalException);
        } catch (IOException ioException) {
            ioException.getLocalizedMessage();
        }
    }
}
