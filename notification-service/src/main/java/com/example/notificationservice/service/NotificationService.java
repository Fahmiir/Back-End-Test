package com.example.notificationservice.service;

import com.example.notificationservice.dto.NotificationRequest;
import com.example.notificationservice.entity.Notification;
import com.example.notificationservice.repository.NotificationLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationLogRepository repo;

    public void save(NotificationRequest request){
        if (repo.existsByEventId(request.getEventId())) return;

        Notification notification = Notification.builder()
                .id(UUID.randomUUID().toString())
                .eventId(request.getEventId())
                .eventType(request.getEventType())
                .orderId(request.getOrderId())
                .paymentId(request.getPaymentId())
                .paymentStatus(request.getPaymentStatus())
                .createdAt(LocalDateTime.now())
                .build();

        repo.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return repo.findAll();
    }

}
