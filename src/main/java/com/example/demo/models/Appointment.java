package com.example.demo.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import java.time.LocalDateTime;

@Data
public class Appointment {
    @Id
    private Long id;
    private Long serviceId;
    private Long masterId;
    private String clientName;
    private String clientPhone;
    private LocalDateTime appointmentTime;
    private String status;
    private LocalDateTime createdAt;
}