package com.example.sample.notice.application.dto;

import com.example.sample.notice.domain.Notice;

import java.time.LocalDateTime;

/**
 * 
 * NoticeListResult - 공지사항 목록 조회 Result
 * 
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
public record NoticeListResult(
        Long id,
        String title,
        String writer,
        int viewCount,
        LocalDateTime regDate) {
    public static NoticeListResult from(Notice notice) {
        return new NoticeListResult(
                notice.getId(),
                notice.getTitle(),
                notice.getWriter(),
                notice.getViewCount(),
                notice.getRegDate());
    }
}