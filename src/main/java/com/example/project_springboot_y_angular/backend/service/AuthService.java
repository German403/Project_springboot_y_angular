package com.example.project_springboot_y_angular.backend.service;

import com.example.project_springboot_y_angular.backend.dto.input.LoginDTO;
import com.example.project_springboot_y_angular.backend.dto.input.RegisterDTO;
import com.example.project_springboot_y_angular.backend.model.Role;
import com.example.project_springboot_y_angular.backend.model.User;
import com.example.project_springboot_y_angular.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String register(RegisterDTO dto) {
        System.out.println("ROL RECIBIDO: " + dto.getRole());

        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            return "El usuario ya existe";
        }

        User user = new User(
                dto.getUsername(),
                passwordEncoder.encode(dto.getPassword()),
                dto.getRole()
        );

        userRepository.save(user);

        return "Usuario registrado";
    }

    public String login(LoginDTO dto) {

        User user = userRepository
                .findByUsername(dto.getUsername())
                .orElse(null);

        if (user == null) {
            return null;
        }

        boolean valid = passwordEncoder.matches(
                dto.getPassword(),
                user.getPassword()
        );

        if (!valid) {
            return null;
        }

        return jwtService.generateToken(user.getUsername(), user.getRole().name());
    }
}

/*
    public String register(RegisterDTO dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            return "El usuario ya existe";
        }

        User user = new User(dto.getUsername(), passwordEncoder.encode(dto.getPassword()));

        userRepository.save(user);

        return "Usuario registrado";
    }

    public boolean login(LoginDTO dto) {

        User user = userRepository.findByUsername(dto.getUsername()).orElse(null);

        if (user == null) {
            return false;
        }

        return passwordEncoder.matches(dto.getPassword(), user.getPassword());
    }
 */