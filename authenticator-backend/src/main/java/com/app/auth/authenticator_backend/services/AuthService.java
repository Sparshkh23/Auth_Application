package com.app.auth.authenticator_backend.services;

import com.app.auth.authenticator_backend.dtos.UserDto;
import com.app.auth.authenticator_backend.entities.User;

public interface AuthService {

    UserDto registerUser(UserDto userDto);

    //Login User
}
