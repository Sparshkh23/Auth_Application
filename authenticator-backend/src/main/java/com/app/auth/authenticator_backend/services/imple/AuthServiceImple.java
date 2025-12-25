package com.app.auth.authenticator_backend.services.imple;

import com.app.auth.authenticator_backend.dtos.UserDto;
import com.app.auth.authenticator_backend.services.AuthService;
import com.app.auth.authenticator_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImple implements AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;


    public UserDto registerUser(UserDto userDto){

        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        UserDto userDto1 = userService.createUser(userDto);

        return userDto1;
    }


}
