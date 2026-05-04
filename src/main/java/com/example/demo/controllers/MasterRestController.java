package com.example.demo.controllers;

import com.example.demo.models.Master;
import com.example.demo.data.MasterRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/masters")
public class MasterRestController {

    @Autowired
    private MasterRepository masterRepo;

    @GetMapping
    public Iterable<Master> getAll() {
        return masterRepo.findAll();
    }

    @GetMapping("/{id}")
    public Master getById(@PathVariable Long id) {
        return masterRepo.findById(id).orElse(null);
    }
}