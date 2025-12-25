package com.app.auth.authenticator_backend.dtos;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public record ApiError(
        int status,
        String error,
        String messgae,
        String path,
        OffsetDateTime timestamp

) {
    public static ApiError of(int status, String error, String messgae, String path){
        return new ApiError(status,error,messgae,path, OffsetDateTime.now(ZoneOffset.UTC));
    }
    public static ApiError of(int status, String error, String message, String path,boolean notDateTime) {
        return new ApiError(status, error, message, path, null);
    }
}
