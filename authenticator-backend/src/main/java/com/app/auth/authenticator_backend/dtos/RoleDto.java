package com.app.auth.authenticator_backend.dtos;

import jakarta.persistence.Column;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class RoleDto {
    private UUID id ;
    private String name;
}
