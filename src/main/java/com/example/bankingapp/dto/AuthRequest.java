package com.example.bankingapp.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
