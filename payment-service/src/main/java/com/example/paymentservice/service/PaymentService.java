package com.example.paymentservice.service;

import com.example.paymentservice.client.OrderClient;
import com.example.paymentservice.entity.PaymentEntity;
import com.example.paymentservice.entity.CallBacklog;
import com.example.paymentservice.repository.CallBackRepo;
import com.example.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repo;
    private final CallBackRepo callbackRepo;
    private final OrderClient orderClient;

    public PaymentEntity create(String orderId, String idemKey){

        // idempotency
        var exist = repo.findByIdempotencyKey(idemKey);
        if(exist.isPresent()) return exist.get();

        PaymentEntity p = PaymentEntity.builder()
                .id(UUID.randomUUID().toString())
                .orderId(orderId)
                .paymentNo("PAY-"+System.currentTimeMillis())
                .idempotencyKey(idemKey)
                .status("INIT")
                .createdAt(LocalDateTime.now())
                .build();

        repo.save(p);

        // simulate gateway
        if(Math.random()<0.2){
            p.setStatus("UNKNOWN"); // timeout
        }else{
            p.setStatus("PENDING");
        }

        return repo.save(p);
    }

    public void callback(String callbackId, String paymentNo, String status){

        if(callbackRepo.existsByCallbackId(callbackId)) return;

        callbackRepo.save(new CallBacklog(UUID.randomUUID().toString(),callbackId));

        PaymentEntity p = repo.findByPaymentNo(paymentNo).orElseThrow();

        if("SUCCESS".equals(p.getStatus()) || "FAILED".equals(p.getStatus()))
            return;

        p.setStatus(status);
        repo.save(p);

        orderClient.update(p.getOrderId(), status);
    }

}
