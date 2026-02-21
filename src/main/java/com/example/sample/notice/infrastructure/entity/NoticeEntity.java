package com.example.sample.notice.infrastructure.entity;

import com.example.sample.global.common.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 
 * - NoticeEntity
 * -
 * - @author system
 * - @version 1.0
 * - @since 2026-02-05
 */
@Entity
@Table(name = "NOTICE")
@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class NoticeEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false, length = 50)
    private String writer;

    @Column(nullable = false)
    private int viewCount;

    @Column(nullable = false)
    private LocalDateTime regDate;
}