package com.example.sample.user.infrastructure.mapper;

import com.example.sample.user.domain.User;
import com.example.sample.user.infrastructure.entity.UserEntity;
import org.springframework.stereotype.Component;

/**
 *
 * UserEntityMapper
 *
 * @author : hhh
 * @version 1.0
 * @since 2026-02-03
 */
@Component
public class UserEntityMapper {

    /**
     * User (Domain) -> UserEntity
     * @param domain
     * @return
     */
    public UserEntity toEntity(User domain) {
        if (domain == null) return null;

        return UserEntity.builder()
                .id(domain.getId())
                .username(domain.getUsername())
                .password(domain.getPassword())
                .displayName(domain.getDisplayName())
                .email(domain.getEmail())
                .role(domain.getRole())
                .status(domain.getStatus())
                .lastLoginAt(domain.getLastLoginAt())
                .build();
    }


    /**
     * UserEntity -> User (Domain)
     * @param entity
     * @return
     */
    public User toDomain(UserEntity entity) {
        if (entity == null) return null;

        return User.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .password(entity.getPassword())
                .displayName(entity.getDisplayName())
                .email(entity.getEmail())
                .role(entity.getRole())
                .status(entity.getStatus())
                .lastLoginAt(entity.getLastLoginAt())
                .build();
    }


}