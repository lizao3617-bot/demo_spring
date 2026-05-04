package com.example.demo.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Service {
    @Id
    private Long id;
    private String name;
    private Double cost;
    private Integer duration;
}