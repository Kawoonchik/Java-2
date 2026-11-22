package com.java.lingvo.configuration;

import com.java.lingvo.security.CurrentUserAuthenticationConverter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.client.oidc.web.logout.OidcClientInitiatedLogoutSuccessHandler;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Optional;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final CurrentUserAuthenticationConverter converter;

    public SecurityConfig(CurrentUserAuthenticationConverter converter) {
        this.converter = converter;
    }

    @Bean
    @ConditionalOnProperty(name = "spring.security.enabled", havingValue = "true", matchIfMissing = true)
    public SecurityFilterChain filterChain(HttpSecurity http, Optional<ClientRegistrationRepository> clientRegistrationRepository) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.DELETE, "/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(converter))
                );

        clientRegistrationRepository.ifPresent(repo -> {
            try {
                OidcClientInitiatedLogoutSuccessHandler logoutSuccessHandler =
                        new OidcClientInitiatedLogoutSuccessHandler(repo);
                logoutSuccessHandler.setPostLogoutRedirectUri("{baseUrl}/store.html");

                http
                        .oauth2Login(oauth2 -> oauth2.defaultSuccessUrl("/store.html", true))
                        .logout(logout -> logout.logoutSuccessHandler(logoutSuccessHandler));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        return http.build();
    }

    @Bean
    @ConditionalOnProperty(name = "spring.security.enabled", havingValue = "false")
    public SecurityFilterChain permitAllFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }
}