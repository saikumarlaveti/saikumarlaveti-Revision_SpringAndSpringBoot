
package com.Config;

import jakarta.servlet.DispatcherType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.HttpSessionEventPublisher;

import com.Model.UserDetails;
import com.repository.IUserDetails;

@Configuration
public class SecurityConfig {

    // 1. Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    // 2. JPA-based UserDetailsService
    @Bean
    public UserDetailsService userDetailsService(IUserDetails userRepo) {

        return username -> {

            UserDetails user = userRepo.findByName(username)
                    .orElseThrow(() ->
                            new UsernameNotFoundException(
                                    "User not found: " + username
                            )
                    );

            String[] authorities = user.getRoles() == null
                    ? new String[0]
                    : user.getRoles().toArray(new String[0]);

            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getName())
                    .password(user.getPwd())
                    .authorities(authorities)
                    .disabled(!Boolean.TRUE.equals(user.getStatus()))
                    .build();
        };
    }

    // 3. Session Registry
    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }

    // 4. Session Event Publisher
    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }

    // 5. Spring Security Configuration
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            UserDetailsService userDetailsService,
            SessionRegistry sessionRegistry) throws Exception {

        http

            // Authorization
            .authorizeHttpRequests(auth -> auth

                // Allow error dispatches
                .dispatcherTypeMatchers(
                        DispatcherType.ERROR
                ).permitAll()

                // Public URLs
                .requestMatchers(
                        "/",
                        "/bank/",
                        "/user/register",
                        "/user/showLogin",
                        "/bank/denied"
                ).permitAll()

                // Authentication required
                .requestMatchers("/bank/offers")
                        .authenticated()

                // CUSTOMER or MANAGER authority
                .requestMatchers("/bank/balance")
                        .hasAnyAuthority("CUSTOMER", "MANAGER")

                // Only MANAGER authority
                .requestMatchers("/bank/loanApprove")
                        .hasAuthority("MANAGER")

                // Remaining URLs
                .anyRequest().authenticated()
            )

            // Form Login
            .formLogin(form -> form
                .loginPage("/user/showLogin")
                .loginProcessingUrl("/user/showLogin")
                .defaultSuccessUrl("/bank/", true)
                .failureUrl("/user/showLogin?error=true")
                .permitAll()
            )

            // Remember Me
            .rememberMe(remember -> remember
                .key("my-unique-remember-me-key")
                .tokenValiditySeconds(86400)
                .userDetailsService(userDetailsService)
            )

            // Session Management
            .sessionManagement(session -> session

                // Session fixation protection
                .sessionFixation(fixation ->
                        fixation.changeSessionId()
                )

                // Maximum two simultaneous sessions
                .maximumSessions(2)
                    .maxSessionsPreventsLogin(true)
                    .sessionRegistry(sessionRegistry)
            )

            // Exception Handling
            .exceptionHandling(exception -> exception
                .accessDeniedPage("/bank/denied")
            )

            // Logout
            .logout(logout -> logout
                .logoutUrl("/signout")
                .logoutSuccessUrl("/user/showLogin?logout=true")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .deleteCookies("JSESSIONID", "remember-me")
                .permitAll()
            );

        return http.build();
    }
}
