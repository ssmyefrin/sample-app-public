package com.example.sample.user.controller.dto;

import com.example.sample.global.security.dto.Token;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginResponse {
    private String userId;
    private String name;
    private String email;
    private Token token;
}
