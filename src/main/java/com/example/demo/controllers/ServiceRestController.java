package com.example.demo.controllers;

import com.example.demo.models.Service;
import com.example.demo.data.ServiceRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/services")
public class ServiceRestController {

    @Autowired
    private ServiceRepository serviceRepo;

    @GetMapping
    public Iterable<Service> getAll() {
        return serviceRepo.findAll();
    }

    @GetMapping("/{id}")
    public Service getById(@PathVariable Long id) {
        return serviceRepo.findById(id).orElse(null);
    }
}