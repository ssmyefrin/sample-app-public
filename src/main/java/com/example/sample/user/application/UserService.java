package com.example.sample.user.application;

import com.example.sample.global.error.CommonException;
import com.example.sample.global.error.SampleErrorCode;
import com.example.sample.global.security.dto.Token;
import com.example.sample.global.security.jwt.JwtTokenProvider;
import com.example.sample.user.controller.dto.LoginRequest;
import com.example.sample.user.controller.dto.LoginResponse;
import com.example.sample.user.controller.dto.SignUpRequest;
import com.example.sample.user.controller.dto.UserInfoResponse;
import com.example.sample.user.domain.User;
import com.example.sample.user.domain.UserReader;
import com.example.sample.user.domain.UserStore;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserReader userReader;
    private final UserStore userStore;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * 회원가입
     * 
     * @param request
     */
    @Transactional
    public void signUp(SignUpRequest request) {
        if (userReader.findByUsername(request.getUsername()).isPresent()) {
            throw new CommonException(SampleErrorCode.LOGIN_DUPLICATE_USERNAME);
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        User user = User.create(
                request.getUsername(),
                encodedPassword,
                request.getDisplayName(),
                request.getEmail());

        userStore.save(user);
    }

    /**
     * 로그인
     * 
     * @param request
     * @return
     */
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        // 사융자 조회
        User user = userReader.findByUsername(request.getUsername())
                .orElseThrow(() -> new CommonException(SampleErrorCode.LOGIN_FAILED));

        // 비밀번호 체크
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new CommonException(SampleErrorCode.LOGIN_FAILED);
        }

        // 토큰 생성
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                user.getUsername(), "", List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole())));

        Token token = jwtTokenProvider.generateToken(authentication);

        return LoginResponse.builder()
                .userId(user.getUsername())
                .name(user.getDisplayName())
                .email(user.getEmail())
                .token(token)
                .build();
    }

    /**
     * 회원 정보 조회
     *
     * @param username
     * @return
     */
    @Transactional(readOnly = true)
    public UserInfoResponse getUserInfo(String username) {
        User user = userReader.findByUsername(username)
                .orElseThrow(() -> new CommonException(SampleErrorCode.USER_NOT_FOUND));
        return UserInfoResponse.builder()
                .userId(user.getUsername())
                .name(user.getDisplayName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
