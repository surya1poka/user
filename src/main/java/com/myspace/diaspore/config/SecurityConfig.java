package com.myspace.diaspore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // ✅ NEW WAY (instead of csrf().disable())
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/v3/api-docs/**",
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/login.html",
                    "/api/**"
                ).permitAll()
                .anyRequest().authenticated()
            )

            // ✅ NEW WAY (instead of formLogin().disable())
            .formLogin(form -> form.disable());

        return http.build();
    }
}