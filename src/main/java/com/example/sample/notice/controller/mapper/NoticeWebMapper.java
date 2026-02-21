package com.example.sample.notice.controller.mapper;

import com.example.sample.notice.application.command.CreateNoticeCommand;
import com.example.sample.notice.application.command.UpdateNoticeCommand;
import com.example.sample.notice.controller.dto.CreateNoticeRequest;
import com.example.sample.notice.controller.dto.UpdateNoticeRequest;
import org.springframework.stereotype.Component;

/**
 * NoticeWebMapper
 * Request → Command 변환
 */
@Component
public class NoticeWebMapper {

    public CreateNoticeCommand toCommand(CreateNoticeRequest request, String writer) {
        return new CreateNoticeCommand(
                request.title(),
                request.content(),
                writer);
    }

    public UpdateNoticeCommand toCommand(Long id, UpdateNoticeRequest request) {
        return new UpdateNoticeCommand(
                id,
                request.title(),
                request.content());
    }
}
