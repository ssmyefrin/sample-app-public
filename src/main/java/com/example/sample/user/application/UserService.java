package com.example.sample.user.application;

import com.example.sample.global.error.CommonException;
import com.example.sample.global.error.SampleErrorCode;
import com.example.sample.global.security.dto.Token;
import com.example.sample.global.security.jwt.JwtTokenProvider;
import com.example.sample.user.application.command.LoginCommand;
import com.example.sample.user.application.command.SignUpCommand;
import com.example.sample.user.application.command.UpdateUserCommand;
import com.example.sample.user.application.dto.LoginResult;
import com.example.sample.user.domain.User;
import com.example.sample.user.domain.UserReader;
import com.example.sample.user.domain.UserStore;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
     * @param command
     */
    @Transactional
    public void signUp(SignUpCommand command) {
        // 중복체크
        if (userReader.findByUsername(command.username()).isPresent()) {
            throw new CommonException(SampleErrorCode.LOGIN_DUPLICATE_USERNAME);
        }
        // 비밀번호 세팅
        String encodedPassword = passwordEncoder.encode(command.password());
        // 가입
        User user = User.create(
                command.username(),
                encodedPassword,
                command.displayName(),
                command.email());
        userStore.save(user);
    }

    /**
     * 로그인수행
     * 
     * @param command
     * @return
     */
    @Transactional
    public LoginResult login(LoginCommand command) {
        // ID 체크
        User user = userReader.getByUsername(command.username());
        // 상태체크
        if (!user.isActive())
            throw new CommonException(SampleErrorCode.USER_NOT_ACTIVE);
        // 비번 체크
        user.validatePassword(command.password(), passwordEncoder);
        User loggedInUser = user.loginSuccess();
        userStore.save(loggedInUser);

        // 토큰발급
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                loggedInUser.getUsername(), "", List.of(new SimpleGrantedAuthority("ROLE_" + loggedInUser.getRole())));
        Token token = jwtTokenProvider.generateToken(authentication);

        return LoginResult.from(loggedInUser, token);
    }

    /**
     * 내 정보 수정
     * 
     * @param command
     */
    @Transactional
    public void updateInfo(UpdateUserCommand command) {
        // ID 체크
        User user = userReader.getByUsername(command.username());
        System.out.println("user:" + command.displayName() + "/" + command.email());
        // 업데이트
        User updatedUser = user.updateInfo(command.displayName(), command.email());
        userStore.save(updatedUser);
    }
    

    /**
     * 회원 탈퇴
     * 
     * @param username
     */
    @Transactional
    public void withdraw(String username) {
        // ID 체크
        User user = userReader.getByUsername(username);
        // 상태변경
        User withdrawnUser = user.withdraw();
        userStore.save(withdrawnUser);
    }

}