package com.example.sample.global.error;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * SampleErrorCode
 *
 * @author : hhh
 * @version 1.0
 * @date : 1/31/26
 */
@Getter
@AllArgsConstructor
public enum SampleErrorCode implements CommonErrorCode{



    // == JWT / 인증 관련 에러 (4000번대) ==
    TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, 4001, "만료된 토큰입니다."),
    TOKEN_INVALID(HttpStatus.UNAUTHORIZED, 4002, "유효하지 않은 토큰입니다."),
    TOKEN_MALFORMED(HttpStatus.UNAUTHORIZED, 4003, "잘못된 토큰 형식입니다."),
    TOKEN_UNSUPPORTED(HttpStatus.UNAUTHORIZED, 4004, "지원하지 않는 토큰입니다."),
    TOKEN_SIGNATURE_ERROR(HttpStatus.UNAUTHORIZED, 4005, "토큰 서명이 유효하지 않습니다."),
    TOKEN_EMPTY(HttpStatus.UNAUTHORIZED, 4006, "토큰이 비어있습니다."),

    //로그인에러
    LOGIN_FAILED(HttpStatus.UNAUTHORIZED, 5000, "아이디 또는 비밀번호가 일치하지 않습니다."),
    LOGIN_DUPLICATE_USERNAME(HttpStatus.CONFLICT, 5001, "이미 존재하는 아이디입니다."),


    USER_NOT_FOUND(HttpStatus.NOT_FOUND, 6000, "존재하지 않는 사용자입니다."),

    // 아까 충돌 났던 권한 없음 에러 -> 4007번으로 할당!
    TOKEN_NO_AUTHORITY(HttpStatus.UNAUTHORIZED, 4007, "토큰에 권한 정보가 없습니다."),

    // == 시스템 관련 에러 (9000번대) ==
    COMMON_SYSTEM_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, 9999, "일시적인 시스템 오류입니다.")
    ;

    private final HttpStatus httpStatus;
    private final int code;
    private final String message;
}
