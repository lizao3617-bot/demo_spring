package com.example.demo.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AppointmentRequest {
    private Long serviceId;
    private Long masterId;
    private String clientName;
    private String clientPhone;
    private LocalDateTime appointmentTime;
}