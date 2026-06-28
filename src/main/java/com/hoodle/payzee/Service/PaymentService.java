package com.hoodle.payzee.Service;

import com.hoodle.payzee.DTO.PaymentRequest;
import com.hoodle.payzee.DTO.PaymentSuccessEvent;
import com.hoodle.payzee.Entity.Payment;
import com.hoodle.payzee.Repository.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private RabbitMQProducer rabbitMQProducer;

    public String processPayment(PaymentRequest request) {

        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setStatus("SUCCESS");
        paymentRepo.save(payment);

        PaymentSuccessEvent event = new PaymentSuccessEvent(request.getOrderId(), "PAID");
        rabbitMQProducer.sendPaymentEvent(event);

        return "Payment processed successfully";
    }
}
