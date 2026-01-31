package com.example.sample.user.infrastructure;

import com.example.sample.user.domain.User;
import com.example.sample.user.domain.UserStore;
import com.example.sample.user.infrastructure.entity.UserEntity;
import com.example.sample.user.infrastructure.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserStoreImpl implements UserStore {

    private final UserJpaRepository userJpaRepository;

    @Override
    public User save(User user) {
        UserEntity entity = UserMapper.MAPPER.toEntity(user);
        return UserMapper.MAPPER.toDomain(userJpaRepository.save(entity));
    }
}
