package com.app.auth.authenticator_backend.dtos;

import org.springframework.http.HttpStatus;

public record ErrorResponse(String message, HttpStatus status) {

}
