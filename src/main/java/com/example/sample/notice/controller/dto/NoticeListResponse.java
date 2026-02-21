package com.example.sample.notice.controller.dto;

import com.example.sample.notice.application.dto.NoticeListResult;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * NoticeListResponse - 공지사항 목록 조회 응답 DTO
 * 
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@Schema(description = "공지사항 목록 조회 응답")
public record NoticeListResponse(
        @Schema(description = "공지사항 ID", example = "1") Long id,

        @Schema(description = "제목", example = "시스템 점검 안내") String title,

        @Schema(description = "작성자", example = "admin") String writer,

        @Schema(description = "조회수", example = "42") int viewCount,

        @Schema(description = "등록일") LocalDateTime regDate

) {
    public static NoticeListResponse from(NoticeListResult result) {
        return new NoticeListResponse(result.id(), result.title(), result.writer(), result.viewCount(),
                result.regDate());
    }
}