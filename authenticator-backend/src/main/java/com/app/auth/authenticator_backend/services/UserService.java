package com.app.auth.authenticator_backend.services;

import com.app.auth.authenticator_backend.dtos.UserDto;
import com.app.auth.authenticator_backend.entities.User;

import java.util.UUID;

public interface UserService {

    UserDto createUser(UserDto userDto);

    UserDto getUserByEmail(String email);

    UserDto updateUser(UserDto userDto, String userId);

    UserDto deleteUser(String userId);

    UserDto getUserById(UUID userId);

    Iterable<UserDto> getAllUsers();

}
