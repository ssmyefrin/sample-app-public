package com.example.sample.user.application.dto;

import com.example.sample.global.security.dto.Token;
import com.example.sample.user.domain.User;

/**
 * 
 * - LoginResult
 * -
 * - @author : hhh
 * - @version 1.0
 * - @since 2026-02-03
 */
public record LoginResult(
                String username,
                String displayName,
                String email,
                Token token) {
        public static LoginResult from(User user, Token token) {
                return new LoginResult(
                                user.getUsername(),
                                user.getDisplayName(),
                                user.getEmail(),
                                token);
        }
}