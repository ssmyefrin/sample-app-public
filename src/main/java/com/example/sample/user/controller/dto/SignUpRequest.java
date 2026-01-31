package com.example.sample.user.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "회원가입 요청")
public class SignUpRequest {
    @NotBlank
    @Schema(description = "사용자 아이디", example = "abc1234")
    private String username;

    @NotBlank
    @Schema(description = "비밀번호")
    private String password;

    @NotBlank
    @Schema(description = "사용자 이름", example = "홍길동")
    private String displayName;

    @Email
    @Schema(description = "이메일", example = "dev@gmail.com")
    private String email;
}
