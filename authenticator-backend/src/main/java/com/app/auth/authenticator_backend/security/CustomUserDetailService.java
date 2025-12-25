package com.app.auth.authenticator_backend.security;

import com.app.auth.authenticator_backend.entities.User;
import com.app.auth.authenticator_backend.exception.ResourceNotFoundException;
import com.app.auth.authenticator_backend.repositeries.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(username).orElseThrow(() -> new BadCredentialsException("Invalid Email or Password !!"));

        return user;
    }
}
