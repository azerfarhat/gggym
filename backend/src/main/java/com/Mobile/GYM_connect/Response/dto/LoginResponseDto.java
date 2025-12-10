package com.Mobile.GYM_connect.Response.dto;

import com.Mobile.GYM_connect.Controller.Enums.Role;

public class LoginResponseDto {
    private String token;
    private Role role; // rôle retourné dans la réponse

    public LoginResponseDto(String token, Role role) {
        this.token = token;
        this.role = role;
    }

    // Getters et Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}