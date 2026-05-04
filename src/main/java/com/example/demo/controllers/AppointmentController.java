package com.example.demo.controllers;

import com.example.demo.models.Appointment;
import com.example.demo.data.AppointmentRepository;
import com.example.demo.dto.AppointmentRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepo;

    @GetMapping
    public Iterable<Appointment> getAll() {
        return appointmentRepo.findAll();
    }

    @PostMapping
    public Appointment create(@RequestBody AppointmentRequest request) {
        Appointment appointment = new Appointment();
        appointment.setServiceId(request.getServiceId());
        appointment.setMasterId(request.getMasterId());
        appointment.setClientName(request.getClientName());
        appointment.setClientPhone(request.getClientPhone());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setStatus("NEW");
        appointment.setCreatedAt(LocalDateTime.now());
        return appointmentRepo.save(appointment);
    }

    @GetMapping("/client/{phone}")
    public List<Appointment> getByClientPhone(@PathVariable String phone) {
        return appointmentRepo.findByClientPhone(phone);
    }
}