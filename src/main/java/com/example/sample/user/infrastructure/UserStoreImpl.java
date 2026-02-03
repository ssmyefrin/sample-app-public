package com.example.sample.user.infrastructure;

import com.example.sample.global.error.CommonException;
import com.example.sample.global.error.SampleErrorCode;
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
        if (user.getId() == null) {
            UserEntity entity = UserMapper.MAPPER.toEntity(user);
            return UserMapper.MAPPER.toDomain(userJpaRepository.save(entity));
        }
        UserEntity existing = userJpaRepository.findById(user.getId())
                .orElseThrow(() -> new CommonException(SampleErrorCode.USER_NOT_FOUND));

        UserMapper.MAPPER.updateEntityFromDomain(user, existing);
        return UserMapper.MAPPER.toDomain(existing);
    }
}
