package com.example.demo.controllers;

import com.example.demo.models.Service;
import com.example.demo.data.ServiceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
@RequestMapping("/admin/services")
public class ServiceController {

    @Autowired
    private ServiceRepository serviceRepo;

    @GetMapping
    public String list() {
        return "service-list";
    }

    @GetMapping("/new")
    public String createForm() {
        return "service-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm() {
        return "service-form";
    }

    @PostMapping("/save")
    @ResponseBody
    public Service save(@RequestBody Service service) {
        return serviceRepo.save(service);
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        serviceRepo.deleteById(id);
        return "redirect:/admin/services";
    }
}