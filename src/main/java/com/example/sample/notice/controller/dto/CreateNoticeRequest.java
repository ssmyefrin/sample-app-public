package com.example.sample.notice.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * 
 * CreateNoticeRequest - 공지사항 등록 요청 DTO
 * 
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@Schema(description = "공지사항 등록 요청")
public record CreateNoticeRequest(
                @NotBlank(message = "제목은 필수입니다") @Schema(description = "제목", example = "시스템 점검 안내") String title,

                @NotBlank(message = "내용은 필수입니다") @Schema(description = "내용", example = "2026년 2월 10일 시스템 점검이 예정되어 있습니다.") String content

) {
}