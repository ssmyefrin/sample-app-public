package com.example.sample.user.controller.dto;

import com.example.sample.global.security.dto.Token;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Schema(description = "로그인 응답")
public class LoginResponse {
    @Schema(description = "사용자 아이디", example = "abc1234")
    private String userId;

    @Schema(description = "사용자 이름", example = "홍길동")
    private String name;

    @Schema(description = "이메일", example = "dev@gmail.com")
    private String email;

    @Schema(description = "JWT 토큰")
    private Token token;
}
