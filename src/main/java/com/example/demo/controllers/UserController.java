package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    @GetMapping("/home")
    public String home() {
        return "user-home";
    }

    @GetMapping("/services")
    public String services() {
        return "user-services";
    }

    @GetMapping("/masters")
    public String masters() {
        return "user-masters";
    }
}