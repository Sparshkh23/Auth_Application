package com.app.auth.authenticator_backend.security;

import com.app.auth.authenticator_backend.entities.User;
import com.app.auth.authenticator_backend.helpers.UserHelper;
import com.app.auth.authenticator_backend.repositeries.UserRepository;
import io.jsonwebtoken.*;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        logger.info("Authorization header : {}", header);

        if(header!= null && header.startsWith("Bearer")){

            //token extract and validate then authentication create and inside security context we will set it.

            String token = header.substring(7);

            try{

                if(!jwtService.isAccessToken(token)){
                    filterChain.doFilter(request,response);
                    return;
                }

                Jws<Claims> parse = jwtService.parse(token);

                Claims payload = parse.getPayload();

                String userId = payload.getSubject();

                UUID UserUuid = UserHelper.parseUUID(userId);

                userRepository.findById(UserUuid).ifPresent( user ->{

                    // Check for user Enable or not

                    if(user.isEnable()){
                        // user fetched form dataBase
                        List<GrantedAuthority> authorities = user.getRoles()==null ? List.of(): user.getRoles().stream()
                                .map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());
                        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                                user.getEmail(),null,authorities);
                        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        //to set the authentication to security context
                        if (SecurityContextHolder.getContext().getAuthentication()== null) {
                            SecurityContextHolder.getContext().setAuthentication(authentication);
                        }
                    }

                });


            } catch (ExpiredJwtException e){
                request.setAttribute("error", "Token Expired");
                //e.printStackTrace();

            } catch (Exception e){
                request.setAttribute("error", "Invalid Token");
                //e.printStackTrace();
            }

        }

        filterChain.doFilter(request,response);

    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException{
        return request.getRequestURI().startsWith("/api/v1/auth");
    }
}
