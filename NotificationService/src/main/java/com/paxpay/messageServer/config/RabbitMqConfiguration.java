package com.paxpay.messageServer.config;

import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.impl.AMQImpl;
import lombok.Getter;
import lombok.Setter;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeoutException;


@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix= "rabbit")
public class RabbitMqConfiguration {

    private List<String> exchanges = new ArrayList<>();
    private List<String> queues = new ArrayList<>();

    @Value("${spring.rabbitmq.username}")
    private String username;
    @Value("${spring.rabbitmq.password}")
    private String password;
    @Value("${spring.rabbitmq.host}")
    private String host;
    @Value("${spring.rabbitmq.virtual-host}")
    private String virtualHost;

    private AmqpAdmin amqpAdmin;
    private Exchange exchange;
    private AMQImpl.Exchange exchangeWay;

    @Bean
    public HashMap<String, AMQImpl.Exchange> createExchange(AmqpAdmin amqpAdmin){
        HashMap<String, AMQImpl.Exchange> exchangeMap = new HashMap<>();
        for (String exchangeName : exchanges) {
            //AMQP.Exchange exchangeWay = AMQP.Exchange.directExchange(exchangeName).build();
            amqpAdmin.declareExchange(exchange);
            exchangeMap.put(exchangeName, exchangeWay);
        }
        return exchangeMap;
    }

    @Bean
    public HashMap<String, Queue> createQueues(AmqpAdmin amqpAdmin){
        HashMap<String, Queue> queueMap = new HashMap<>();
        for (String queueName : queues) {

            Queue queuing = QueueBuilder
                    .durable(queueName)
                    .build();
            //AMQImpl.Queue queuing = AMQImpl.Queue.durable(queueName).build();
            amqpAdmin.declareQueue(queuing);
            queueMap.put(queueName, queuing);
        }
        return queueMap;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(org.springframework.amqp.rabbit.connection.ConnectionFactory connectionFactory, MessageConverter messageConverter){
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setMessageConverter(messageConverter);
        factory.setConnectionFactory(connectionFactory);
        return factory;
    }

    @Bean
    public ConnectionFactory createConnection() throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setUsername(username);
        factory.setPassword(password);
        factory.setPort(5672);
        factory.setVirtualHost(virtualHost);
        factory.setHost(host);
        factory.setNetworkRecoveryInterval(1000);
        factory.setAutomaticRecoveryEnabled(true);

//        Connection connect = factory.newConnection();
        return factory;
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public AmqpTemplate rabbitTemplate(org.springframework.amqp.rabbit.connection.ConnectionFactory connectionFactory) {

        final RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);

        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }




}
