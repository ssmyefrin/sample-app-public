package com.example.sample.global.security.dto;

import lombok.Builder;
import lombok.Getter;

/**
 * Token
 *
 * @author : hhh
 * @version 1.0
 * @date : 1/31/26
 */
@Builder
@Getter
public class Token {
    private String grantType;
    private String accessToken;
    private String refreshToken;
    private Long accessTokenExpiresIn;
}
