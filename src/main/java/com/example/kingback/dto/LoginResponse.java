package com.example.kingback.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private UserResponseDTO user;
}
