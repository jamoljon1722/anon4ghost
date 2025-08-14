package com.ghost4hat.anon_4hat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
        .allowedOrigins("http://192.168.100.74:5500")
        .allowedMethods("*")
        .allowedHeaders("*")
        .allowCredentials(true);
    }
}
