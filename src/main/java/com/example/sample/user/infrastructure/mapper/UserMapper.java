package com.example.sample.user.infrastructure.mapper;

import com.example.sample.global.common.mapper.EntityMapper;
import com.example.sample.user.domain.User;
import com.example.sample.user.infrastructure.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * UserMapper
 *
 * @author : hhh
 * @version 1.0
 * @date : 1/31/26
 */
@Mapper
public interface UserMapper extends EntityMapper<User, UserEntity> {
    UserMapper MAPPER = Mappers.getMapper(UserMapper.class);
}
