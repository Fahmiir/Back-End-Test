package com.example.notificationservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="NOTIF", uniqueConstraints = @UniqueConstraint(columnNames="eventId"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    private String id;

    @Column(nullable = false)
    private String eventId;

    private String eventType;
    private String orderId;
    private String paymentId;
    private String paymentStatus;
    private LocalDateTime createdAt;

}
