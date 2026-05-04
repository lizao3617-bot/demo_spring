package com.example.demo.dto;

import com.example.demo.models.User;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;

@Data
public class RegistrationForm {
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phone;

    public User toUser(PasswordEncoder passwordEncoder) {
        return new User(
                null,
                username,
                passwordEncoder.encode(password),
                fullName,
                email,
                phone,
                "ROLE_USER"
        );
    }
}