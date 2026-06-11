package com.example.project_springboot_y_angular.backend.dto.output;

public class AuthOutputDTO {
    private String token;

    public AuthOutputDTO() {}

    public AuthOutputDTO(String token) {
        this.token = token;
    }

    public String getToken() {return token;}

    public void setToken(String token) {
        this.token = token;
    }
}
