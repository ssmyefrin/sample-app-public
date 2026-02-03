package com.example.sample.user.application.command;

import lombok.Builder;

/**

 - UpdateUserCommand
 -
 - @author : hhh
 - @version 1.0
 - @since 2026-02-03
 */
@Builder
public record UpdateUserCommand(
        String username,
        String displayName,
        String email
) {}