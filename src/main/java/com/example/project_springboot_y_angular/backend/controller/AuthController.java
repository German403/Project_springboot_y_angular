package com.example.project_springboot_y_angular.backend.controller;

import com.example.project_springboot_y_angular.backend.dto.input.LoginDTO;
import com.example.project_springboot_y_angular.backend.dto.input.RegisterDTO;
import com.example.project_springboot_y_angular.backend.dto.output.AuthOutputDTO;
import com.example.project_springboot_y_angular.backend.service.AuthService;
import com.example.project_springboot_y_angular.backend.service.JwtService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@Tag(name = "1. Autenticación")
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterDTO request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthOutputDTO login(@RequestBody LoginDTO request) {
        System.out.println("LOGIN EJECUTADO");

        System.out.println("Usuario: " + request.getUsername() +
        "\nContraseña: " + request.getPassword());

        String token = authService.login(request);

        return new AuthOutputDTO(token);
    }

    @GetMapping("/test")
    public String testToken(
            @RequestParam String token) {

        return jwtService.extractUsername(token);
    }
}