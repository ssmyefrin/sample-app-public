package com.example.sample.notice.controller;

import com.example.sample.global.common.ApiResult;
import com.example.sample.global.common.PageResult;
import com.example.sample.global.common.annotation.CurrentUserId;
import com.example.sample.notice.application.NoticeQueryService;
import com.example.sample.notice.application.NoticeService;
import com.example.sample.notice.application.dto.NoticeDetailResult;
import com.example.sample.notice.controller.dto.CreateNoticeRequest;
import com.example.sample.notice.controller.dto.NoticeDetailResponse;
import com.example.sample.notice.controller.dto.NoticeListResponse;
import com.example.sample.notice.controller.dto.UpdateNoticeRequest;
import com.example.sample.notice.controller.mapper.NoticeWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

/**
 * 
 * NoticeController - 공지사항 API
 * 
 * @author system
 * @version 1.0
 * @since 2026-02-05
 */
@RestController
@RequestMapping("/notices")
@RequiredArgsConstructor
@Tag(name = "Notice API", description = "공지사항 CRUD API")
public class NoticeController {

        private final NoticeService noticeService;
        private final NoticeQueryService noticeQueryService;
        private final NoticeWebMapper noticeWebMapper;

        /**
         * 공지사항 목록 조회
         * 
         * @param pageable
         * @return
         */
        @Operation(summary = "공지사항 목록 조회", description = "공지사항 목록을 페이징하여 조회합니다.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "조회 성공")
        })
        @Parameters({
                        @Parameter(name = "page", description = "페이지 번호 (0..N)", example = "0"),
                        @Parameter(name = "size", description = "페이지당 항목 수", example = "10"),
                        @Parameter(name = "sort", description = "정렬 기준 (변수명,asc|desc)", example = "id,desc")
        })
        @GetMapping
        public ApiResult<PageResult<NoticeListResponse>> getNoticeList(
                        @ParameterObject @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
                var result = noticeQueryService.getNoticeList(pageable)
                                .map(NoticeListResponse::from);
                return ApiResult.ok(new PageResult<>(result));
        }

        /**
         * 공지사항 상세조회
         * 
         * @param id
         * @return
         */
        @Operation(summary = "공지사항 상세 조회", description = "공지사항 상세 내용을 조회합니다. 조회 시 조회수가 증가합니다.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "조회 성공"),
                        @ApiResponse(responseCode = "404", description = "공지사항을 찾을 수 없음")
        })
        @GetMapping("/{id}")
        public ApiResult<NoticeDetailResponse> getNoticeDetail(
                        @Parameter(description = "공지사항 ID") @PathVariable Long id) {
                NoticeDetailResult result = noticeQueryService.getNoticeDetail(id);
                return ApiResult.ok(NoticeDetailResponse.from(result));
        }

        /**
         * 공지사항 등록
         * 
         * @param username
         * @param request
         * @return
         */
        @Operation(summary = "공지사항 등록", description = "새로운 공지사항을 등록합니다.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "등록 성공"),
                        @ApiResponse(responseCode = "400", description = "입력값 검증 실패")
        })
        @PostMapping
        public ApiResult<Long> createNotice(
                        @CurrentUserId String username,
                        @RequestBody @Valid CreateNoticeRequest request) {
                Long noticeId = noticeService.create(noticeWebMapper.toCommand(request, username));
                return ApiResult.ok(noticeId);
        }

        /**
         * 공지사항 수정
         * 
         * @param id
         * @param request
         * @return
         */
        @Operation(summary = "공지사항 수정", description = "기존 공지사항을 수정합니다.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "수정 성공"),
                        @ApiResponse(responseCode = "404", description = "공지사항을 찾을 수 없음")
        })
        @PatchMapping("/{id}")
        public ApiResult<Void> updateNotice(
                        @Parameter(description = "공지사항 ID") @PathVariable Long id,
                        @RequestBody @Valid UpdateNoticeRequest request) {
                noticeService.update(noticeWebMapper.toCommand(id, request));
                return ApiResult.ok();
        }

        /**
         * 공지사항 삭제
         * 
         * @param id
         * @return
         */
        @Operation(summary = "공지사항 삭제", description = "공지사항을 삭제합니다.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "삭제 성공"),
                        @ApiResponse(responseCode = "404", description = "공지사항을 찾을 수 없음")
        })
        @DeleteMapping("/{id}")
        public ApiResult<Void> deleteNotice(@Parameter(description = "공지사항 ID") @PathVariable Long id) {
                noticeService.delete(id);
                return ApiResult.ok();
        }
}