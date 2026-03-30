package com.example.paymentservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.*;

@Entity
@Table(name="CALLBACK_LOG", uniqueConstraints = {
        @UniqueConstraint(columnNames = "callbackId")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CallBacklog {

    @Id
    private String id;

    private String callbackId;

}
