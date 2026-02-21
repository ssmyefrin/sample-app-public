package com.example.sample.notice.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * NoticeReader - 조회 전용 인터페이스 (Port)
 *
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
public interface NoticeReader {
    Optional<Notice> findById(Long id);

    Notice getById(Long id);

    Page<Notice> findAll(Pageable pageable);
}