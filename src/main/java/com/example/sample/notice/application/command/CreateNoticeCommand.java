package com.example.sample.notice.application.command;

import lombok.Builder;

/**
 * 공지사항 등록 커맨드
 * @param title
 * @param content
 * @param writer
 */
@Builder
public record CreateNoticeCommand(
        String title,
        String content,
        String writer) {
}
