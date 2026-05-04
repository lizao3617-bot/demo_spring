package com.example.demo.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Master {
    @Id
    private Long id;
    private String fullName;
    private String position;
    private String phone;
}