package com.example.sample.notice.application;

import com.example.sample.notice.application.command.CreateNoticeCommand;
import com.example.sample.notice.application.command.UpdateNoticeCommand;
import com.example.sample.notice.domain.Notice;
import com.example.sample.notice.domain.NoticeReader;
import com.example.sample.notice.domain.NoticeStore;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 
 * NoticeService - 명령(CUD) 서비스
 * 
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@Service
@RequiredArgsConstructor
public class NoticeService {

    private final NoticeReader noticeReader;
    private final NoticeStore noticeStore;

    @Transactional
    public Long create(CreateNoticeCommand command) {
        Notice notice = Notice.create(
                command.title(),
                command.content(),
                command.writer());
        Notice saved = noticeStore.create(notice);
        return saved.getId();
    }

    @Transactional
    public void update(UpdateNoticeCommand command) {
        Notice notice = noticeReader.getById(command.id());
        Notice updated = notice.update(command.title(), command.content());
        noticeStore.update(updated);
    }

    @Transactional
    public void delete(Long id) {
        noticeStore.delete(id);
    }
}