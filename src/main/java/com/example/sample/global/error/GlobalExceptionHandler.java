package com.example.sample.global.error;

import com.example.sample.global.common.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. 우리가 정의한 커스텀 예외 처리 (제일 중요)
    @ExceptionHandler(CommonException.class)
    public ResponseEntity<ApiResponse<Void>> handleCustomException(CommonException e) {
        log.warn("CustomException: {}", e.getErrorCode().getMessage());
        return ResponseEntity
                .status(e.getErrorCode().getHttpStatus()) // Enum에서 상태 꺼냄
                .body(ApiResponse.nok(e.getErrorCode()));
    }

    // 2. 예상치 못한 시스템 예외 처리 (NullPointer 등)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception e) {
        log.error("UnhandledException: ", e);
        // 여기서만 수동으로 500 지정
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.nok(SampleErrorCode.COMMON_SYSTEM_ERROR));
    }
}
