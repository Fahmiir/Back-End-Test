package com.example.notificationservice.dto;
import lombok.Data;

@Data
public class NotificationRequest {

    private String eventId;
    private String eventType;
    private String orderId;
    private String paymentId;
    private String paymentStatus;

}
