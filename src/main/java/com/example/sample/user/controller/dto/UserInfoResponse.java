package com.example.sample.user.controller.dto;

import com.example.sample.user.domain.UserRole;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserInfoResponse {

    @Schema(description = "로그인 아이디", example = "abc1234")
    private String userId;

    @Schema(description = "사용자 이름", example = "홍길동")
    private String name;

    @Schema(description = "이메일", example = "dev@gmail.com")
    private String email;

    @Schema(description = "권한", example = "USER")
    private UserRole role;
}
