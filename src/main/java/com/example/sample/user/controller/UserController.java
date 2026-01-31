package com.example.sample.user.controller;

import com.example.sample.global.common.ApiResult;
import com.example.sample.global.common.annotation.CurrentUserId;
import com.example.sample.user.application.UserService;
import com.example.sample.user.controller.dto.LoginRequest;
import com.example.sample.user.controller.dto.LoginResponse;
import com.example.sample.user.controller.dto.SignUpRequest;
import com.example.sample.user.controller.dto.UserInfoResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "User API", description = "회원 가입, 로그인 및 유저 관리")
public class UserController {
    private final UserService userService;

    @Operation(summary = "회원가입", description = "아이디, 비밀번호, 이름을 받아 새로운 사용자를 등록합니다.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "회원가입 성공"),
            @ApiResponse(responseCode = "400", description = "입력값 검증 실패"),
            @ApiResponse(responseCode = "409", description = "이미 존재하는 아이디")
    })
    @PostMapping("/signup")
    public ApiResult<Void> signUp(@RequestBody @Valid SignUpRequest request) {
        userService.signUp(request);
        return ApiResult.ok();
    }

    @Operation(summary = "로그인", description = "아이디와 비밀번호로 인증 후 토큰을 발급받습니다.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "로그인 성공 (토큰 발급 완료)"),
            @ApiResponse(responseCode = "400", description = "입력값 형식 오류"),
            @ApiResponse(responseCode = "401", description = "아이디 또는 비밀번호 불일치")
    })
    @PostMapping("/login")
    public ApiResult<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        return ApiResult.ok(userService.login(request));
    }

    @Operation(summary = "회원 정보 조회", description = "현재 로그인한 사용자의 정보를 조회합니다.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "401", description = "인증 실패")
    })
    @GetMapping("/info")
    public ApiResult<UserInfoResponse> getUserInfo(@CurrentUserId String userId) {
        return ApiResult.ok(userService.getUserInfo(userId));
    }
}
