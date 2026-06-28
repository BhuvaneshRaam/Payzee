package com.hoodle.payzee.Controller;

import com.hoodle.payzee.DTO.PaymentRequest;
import com.hoodle.payzee.Repository.PaymentRepo;
import com.hoodle.payzee.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/payments")
public class PaymentController {

    @Autowired
    PaymentService paymentService;

    @PostMapping(value = "/save")
    public ResponseEntity<?> processPayment(@RequestBody PaymentRequest request) {
        return ResponseEntity.status(201).body(paymentService.processPayment(request));
    }
}
