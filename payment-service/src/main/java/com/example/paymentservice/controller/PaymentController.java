package com.example.paymentservice.controller;

import com.example.paymentservice.entity.PaymentEntity;
import com.example.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentController {


    private final PaymentService service;

    @PostMapping("/payments")
    public PaymentEntity create(
            @RequestParam String orderId,
            @RequestHeader("Idempotency-Key") String key){
        return service.create(orderId,key);
    }

    @PostMapping("/payments/callback")
    public String callback(
            @RequestParam String callbackId,
            @RequestParam String paymentNo,
            @RequestParam String status){

        service.callback(callbackId,paymentNo,status);
        return "OK";
    }

}
