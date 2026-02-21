package com.example.sample.notice.infrastructure;

import com.example.sample.global.error.CommonException;
import com.example.sample.global.error.SampleErrorCode;
import com.example.sample.notice.domain.Notice;
import com.example.sample.notice.domain.NoticeReader;
import com.example.sample.notice.infrastructure.mapper.NoticeEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * 
 * NoticeReaderImpl - Reader 구현체
 *
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@Component
@RequiredArgsConstructor
public class NoticeReaderImpl implements NoticeReader {

    private final NoticeJpaRepository noticeJpaRepository;
    private final NoticeEntityMapper noticeEntityMapper;

    @Override
    public Optional<Notice> findById(Long id) {
        return noticeJpaRepository.findById(id)
                .map(noticeEntityMapper::toDomain);
    }

    @Override
    public Notice getById(Long id) {
        return findById(id)
                .orElseThrow(() -> new CommonException(SampleErrorCode.NOTICE_NOT_FOUND));
    }

    @Override
    public Page<Notice> findAll(Pageable pageable) {
        return noticeJpaRepository.findAll(pageable)
                .map(noticeEntityMapper::toDomain);
    }
}