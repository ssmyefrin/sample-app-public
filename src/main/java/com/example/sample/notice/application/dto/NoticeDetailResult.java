package com.example.sample.notice.application.dto;

import com.example.sample.notice.domain.Notice;

import java.time.LocalDateTime;

/**
 * NoticeDetailResult - 공지사항 상세 조회 Result
 *
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
public record NoticeDetailResult(
        Long id,
        String title,
        String content,
        String writer,
        int viewCount,
        LocalDateTime regDate) {
    public static NoticeDetailResult from(Notice notice) {
        return new NoticeDetailResult(
                notice.getId(),
                notice.getTitle(),
                notice.getContent(),
                notice.getWriter(),
                notice.getViewCount(),
                notice.getRegDate());
    }
}
