package com.example.sample.notice.domain;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 
 * Notice Domain Model
 * 
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@Getter
@Builder(toBuilder = true)
public class Notice {
    private final Long id;
    private final String title;
    private final String content;
    private final String writer;
    private final int viewCount;
    private final LocalDateTime regDate;


    public static Notice create(String title, String content, String writer) {
        return Notice.builder()
                .title(title)
                .content(content)
                .writer(writer)
                .viewCount(0)
                .regDate(LocalDateTime.now())
                .build();
    }

    public Notice update(String title, String content) {
        return this.toBuilder()
                .title(title != null ? title : this.title)
                .content(content != null ? content : this.content)
                .build();
    }


    public Notice increaseViewCount() {
        return this.toBuilder()
                .viewCount(this.viewCount + 1)
                .build();
    }
}