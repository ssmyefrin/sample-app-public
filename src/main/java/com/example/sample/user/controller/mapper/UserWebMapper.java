package com.example.sample.user.controller.mapper;
import com.example.sample.user.application.command.LoginCommand;
import com.example.sample.user.application.command.SignUpCommand;
import com.example.sample.user.application.command.UpdateUserCommand;
import com.example.sample.user.application.dto.LoginResult;
import com.example.sample.user.application.dto.UserInfoResult;
import com.example.sample.user.controller.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**

 - UserWebMapper
 -
 - @author : hhh
 - @version 1.0
 - @since 2026-02-03
 */
@Mapper
public interface UserWebMapper {
    UserWebMapper WEB_MAPPER = Mappers.getMapper(UserWebMapper.class);
    LoginCommand toCommand(LoginRequest loginRequest);
    UpdateUserCommand toCommand(String username, UpdateUserRequest request);
    SignUpCommand toCommand(SignUpRequest request);
    LoginResponse toResponse(LoginResult result);
    UserInfoResponse toResponse(UserInfoResult result);
}