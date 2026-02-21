package com.example.sample.notice.infrastructure;

import com.example.sample.global.error.CommonException;
import com.example.sample.global.error.SampleErrorCode;
import com.example.sample.notice.domain.Notice;
import com.example.sample.notice.domain.NoticeStore;
import com.example.sample.notice.infrastructure.entity.NoticeEntity;
import com.example.sample.notice.infrastructure.mapper.NoticeEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 
 * NoticeStoreImpl - Store 구현체
 *
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@Component
@RequiredArgsConstructor
public class NoticeStoreImpl implements NoticeStore {

    private final NoticeJpaRepository noticeJpaRepository;
    private final NoticeEntityMapper noticeEntityMapper;

    @Override
    public Notice create(Notice notice) {
        NoticeEntity entity = noticeEntityMapper.toEntity(notice);
        NoticeEntity saved = noticeJpaRepository.save(entity);
        return noticeEntityMapper.toDomain(saved);
    }

    @Override
    public void update(Notice notice) {
        if (notice.getId() == null || !noticeJpaRepository.existsById(notice.getId())) {
            throw new CommonException(SampleErrorCode.NOTICE_NOT_FOUND);
        }
        NoticeEntity entity = noticeEntityMapper.toEntity(notice);
        noticeJpaRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        if (!noticeJpaRepository.existsById(id)) {
            throw new CommonException(SampleErrorCode.NOTICE_NOT_FOUND);
        }
        noticeJpaRepository.deleteById(id);
    }
}