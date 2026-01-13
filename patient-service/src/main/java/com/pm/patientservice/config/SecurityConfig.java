//package com.pm.patientservice.config;
//
//
//
//import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                // 2. Authorize H2 Console specifically
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/h2-console/**").permitAll()
//                        .anyRequest().authenticated()
//                )
//
//                // 3. Disable CSRF for H2 Console (Required to log in)
//                .csrf(csrf -> csrf
//                        .ignoringRequestMatchers(PathRequest.toH2Console())
//                )
//
//                // 4. Allow Frames (Required because H2 uses iframes)
//                .headers(headers -> headers
//                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
//                );
//
//        return http.build();
//    }
//}