package com.paxpay.messageServer.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Getter
@Setter
public class RabbitBindingConfig {

    @Value("${spring.rabbitmq.template.default-receive.queue}")
    private String queue;
    @Value("${spring.rabbitmq.template.exchange}")
    private String exchange;
    @Value("${spring.rabbitmq.template.routing-key}")
    private String routingKey;

    private List<RabbitBindingConfig> bindings = new ArrayList<>();

    @Bean
    public List<Binding> createBindings(AmqpAdmin amqpAdmin, HashMap<String, Queue> queueMap, HashMap<String, Exchange> exchangeMap){
        List<Binding> bindingList = new ArrayList<>();
        for (RabbitBindingConfig bindingConfig : bindings){
            Binding binding = BindingBuilder.bind  (queueMap.get(bindingConfig.getQueue()))
                    .to(exchangeMap.get(bindingConfig.getExchange()))
                    .with(bindingConfig.getRoutingKey()).noargs();
                    amqpAdmin.declareBinding(binding);
        }
        return bindingList;
    }

}
