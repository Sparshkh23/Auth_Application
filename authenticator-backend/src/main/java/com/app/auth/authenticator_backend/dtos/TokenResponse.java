package com.app.auth.authenticator_backend.dtos;

import com.app.auth.authenticator_backend.entities.User;

public record TokenResponse(
        String accessToken,
        String refreshToken,
        long expiresIn,
        String tokenType,
        UserDto user

) {

    public static TokenResponse of(String accessToken, String refreshToken, long expiresIn, UserDto user){
        return new TokenResponse(accessToken, refreshToken, expiresIn, "Bearer", user);
    }

}
