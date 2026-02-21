package com.example.sample.notice.application;

import com.example.sample.notice.application.dto.NoticeDetailResult;
import com.example.sample.notice.application.dto.NoticeListResult;
import com.example.sample.notice.domain.Notice;
import com.example.sample.notice.domain.NoticeReader;
import com.example.sample.notice.domain.NoticeStore;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 
 * NoticeQueryService - 조회(Read) 서비스
 * 
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class NoticeQueryService {

    private final NoticeReader noticeReader;
    private final NoticeStore noticeStore;

    /**
     * 공지사항 목록 조회
     */
    public Page<NoticeListResult> getNoticeList(Pageable pageable) {
        return noticeReader.findAll(pageable)
                .map(NoticeListResult::from);
    }

    /**
     * 공지사항 상세 조회 (조회수 증가)
     */
    @Transactional
    public NoticeDetailResult getNoticeDetail(Long id) {
        Notice notice = noticeReader.getById(id);
        Notice updated = notice.increaseViewCount();
        noticeStore.update(updated);
        return NoticeDetailResult.from(updated);
    }
}