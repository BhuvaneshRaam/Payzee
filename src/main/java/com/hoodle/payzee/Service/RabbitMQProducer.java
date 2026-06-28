package com.hoodle.payzee.Service;

import com.hoodle.payzee.Config.RabbitMQConfig;
import com.hoodle.payzee.DTO.PaymentSuccessEvent;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProducer {

    @Autowired
    AmqpTemplate amqpTemplate;

    public void sendPaymentEvent(PaymentSuccessEvent event) {
        amqpTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                event
        );
    }
}
