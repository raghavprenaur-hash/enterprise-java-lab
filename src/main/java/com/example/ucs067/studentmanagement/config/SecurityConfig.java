package com.example.ucs067.studentmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            // CSRF is disabled only because this is a stateless HTTP Basic REST API used with cURL.
            // Do not disable it in browser apps that use cookie-based sessions.
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                // Public endpoint, left open to compare with protected ones
                .requestMatchers(
                    HttpMethod.GET, "/hello"
                ).permitAll()

                // Everything else (/students, /courses, ...) needs a username and password
                .anyRequest().authenticated()
            )

            // Credentials are sent in the Authorization header on every request
            .httpBasic(withDefaults());

        return http.build();
    }
}
