package com.example.paymentservice.repository;

import com.example.paymentservice.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<PaymentEntity,String> {

    Optional<PaymentEntity> findByIdempotencyKey(String key);
    Optional<PaymentEntity> findByPaymentNo(String no);

}
