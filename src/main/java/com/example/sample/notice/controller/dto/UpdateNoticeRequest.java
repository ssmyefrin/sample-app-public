package com.example.sample.notice.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 수정 요청")
public record UpdateNoticeRequest(
                @Schema(description = "제목", example = "시스템 점검 안내 (수정)") String title,

                @Schema(description = "내용", example = "점검 일정이 변경되었습니다.") String content) {
}
