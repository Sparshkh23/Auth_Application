package com.app.auth.authenticator_backend.config;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.beans.BeanProperty;

@Configuration
public class ProjectConfig {

    @Bean
    public ModelMapper modeelMapper(){
        return new ModelMapper();
    }
}
