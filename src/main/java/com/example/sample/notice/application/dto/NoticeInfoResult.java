package com.example.sample.notice.application.dto;

import com.example.sample.notice.domain.Notice;

import java.time.LocalDateTime;

/**
 * NoticeInfoResult
 * 공지사항 상세 조회 결과 DTO
 */
public record NoticeInfoResult(
        Long id,
        String title,
        String content,
        String writer,
        int viewCount,
        LocalDateTime regDate) {
    public static NoticeInfoResult from(Notice notice) {
        return new NoticeInfoResult(
                notice.getId(),
                notice.getTitle(),
                notice.getContent(),
                notice.getWriter(),
                notice.getViewCount(),
                notice.getRegDate());
    }
}
