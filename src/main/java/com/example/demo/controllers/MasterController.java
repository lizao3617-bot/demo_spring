package com.example.demo.controllers;

import com.example.demo.models.Master;
import com.example.demo.data.MasterRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
@RequestMapping("/admin/masters")
public class MasterController {

    @Autowired
    private MasterRepository masterRepo;

    @GetMapping
    public String list() {
        return "master-list";
    }

    @GetMapping("/new")
    public String createForm() {
        return "master-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm() {
        return "master-form";
    }

    @PostMapping("/save")
    @ResponseBody
    public Master save(@RequestBody Master master) {
        return masterRepo.save(master);
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        masterRepo.deleteById(id);
        return "redirect:/admin/masters";
    }
}