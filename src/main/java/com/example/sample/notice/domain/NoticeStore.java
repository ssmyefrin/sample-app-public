package com.example.sample.notice.domain;

/**
 * NoticeStore - 저장/수정/삭제 인터페이스 (Port)
 *
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
public interface NoticeStore {
    Notice create(Notice notice);

    void update(Notice notice);

    void delete(Long id);
}