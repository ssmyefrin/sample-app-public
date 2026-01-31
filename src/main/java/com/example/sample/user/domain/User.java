package com.example.sample.user.domain;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class User {
    private final Long id;
    private final String username;
    private final String password;
    private final String displayName;
    private final String email;
    private final UserRole role;
    private final UserStatus status;
    private final LocalDateTime lastLoginAt;

    public static User create(String username, String password, String displayName, String email) {
        return User.builder()
                .username(username)
                .password(password)
                .displayName(displayName)
                .email(email)
                .role(UserRole.USER)
                .status(UserStatus.ACTIVE)
                .build();
    }
}
