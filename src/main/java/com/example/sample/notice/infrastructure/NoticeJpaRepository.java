package com.example.sample.notice.infrastructure;

import com.example.sample.notice.infrastructure.entity.NoticeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 
 * NoticeJpaRepository
 *
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
public interface NoticeJpaRepository extends JpaRepository<NoticeEntity, Long> {
}