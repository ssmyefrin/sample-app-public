package com.example.sample.notice.application.command;

import lombok.Builder;

/**
 * 공지사항 수정커맨드
 * @param id
 * @param title
 * @param content
 */
@Builder
public record UpdateNoticeCommand(
        Long id,
        String title,
        String content) {
}
