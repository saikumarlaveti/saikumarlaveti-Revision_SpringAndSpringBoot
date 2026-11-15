
package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            // Authorization
            .authorizeHttpRequests(auth -> auth

                // Public URLs
                .requestMatchers("/", "/login", "/home").permitAll()

                // All other URLs require authentication
                .anyRequest().authenticated()
            )

            // Form Login
            .formLogin(form -> form
                .permitAll()
            )

            // OAuth2 Login
            .oauth2Login(oauth2 -> oauth2
                .loginPage("/login")
            );

        return http.build();
    }
}
