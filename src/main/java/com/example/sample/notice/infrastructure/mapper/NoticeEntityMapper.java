package com.example.sample.notice.infrastructure.mapper;

import com.example.sample.global.common.mapper.EntityMapper;
import com.example.sample.notice.domain.Notice;
import com.example.sample.notice.infrastructure.entity.NoticeEntity;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 
 * - NoticeEntityMapper - Domain ↔ Entity 변환
 * -
 * - @author system
 * - @version 1.0
 * - @since 2026-02-05
 */
@Component
public class NoticeEntityMapper implements EntityMapper<Notice, NoticeEntity> {

    @Override
    public NoticeEntity toEntity(Notice domain) {
        return NoticeEntity.builder()
                .id(domain.getId())
                .title(domain.getTitle())
                .content(domain.getContent())
                .writer(domain.getWriter())
                .viewCount(domain.getViewCount())
                .regDate(domain.getRegDate())
                .build();
    }

    @Override
    public Notice toDomain(NoticeEntity entity) {
        return Notice.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .writer(entity.getWriter())
                .viewCount(entity.getViewCount())
                .regDate(entity.getRegDate())
                .build();
    }

    @Override
    public List<Notice> toDomainList(List<NoticeEntity> entityList) {
        return entityList.stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<NoticeEntity> toEntityList(List<Notice> domainList) {
        return domainList.stream()
                .map(this::toEntity)
                .toList();
    }
}