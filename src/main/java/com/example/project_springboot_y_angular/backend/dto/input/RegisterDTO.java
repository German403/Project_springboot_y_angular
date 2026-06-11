package com.example.project_springboot_y_angular.backend.dto.input;

import com.example.project_springboot_y_angular.backend.model.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RegisterDTO {

    @NotBlank
    private String username;

    @NotBlank
    @Schema(example = "1234")
    private String password;

    @NotNull
    @Schema(example = "USER")
    private Role role;

    public RegisterDTO() {}

    public RegisterDTO(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
