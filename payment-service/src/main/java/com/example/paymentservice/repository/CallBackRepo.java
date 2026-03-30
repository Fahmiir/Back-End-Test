package com.example.paymentservice.repository;

import com.example.paymentservice.entity.CallBacklog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CallBackRepo extends JpaRepository<CallBacklog,String> {

    boolean existsByCallbackId(String id);


}
