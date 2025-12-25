package com.app.auth.authenticator_backend.dtos;

public record LoginRequest(
        String email,
        String password

) {
}
