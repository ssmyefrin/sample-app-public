package com.example.sample.notice.controller.dto;

import com.example.sample.notice.application.dto.NoticeInfoResult;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "공지사항 상세 응답")
public record NoticeInfoResponse(
        @Schema(description = "공지사항 ID", example = "1") Long id,

        @Schema(description = "제목", example = "시스템 점검 안내") String title,

        @Schema(description = "내용", example = "2026년 2월 10일 오전 2시~4시 시스템 점검 예정입니다.") String content,

        @Schema(description = "작성자", example = "관리자") String writer,

        @Schema(description = "조회수", example = "42") int viewCount,

        @Schema(description = "등록일", example = "2026-02-05T10:30:00") LocalDateTime regDate) {
    public static NoticeInfoResponse from(NoticeInfoResult result) {
        return new NoticeInfoResponse(
                result.id(),
                result.title(),
                result.content(),
                result.writer(),
                result.viewCount(),
                result.regDate());
    }
}
