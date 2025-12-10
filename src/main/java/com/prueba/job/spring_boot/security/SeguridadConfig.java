package com.prueba.job.spring_boot.security;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SeguridadConfig {
    @Value("${api.key}")
    private String API_KEY;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth -> auth
            .requestMatchers(
                "/swagger-ui/**",
                "/v3/**",
                "/swagger-resources/**",
                "/webjars/**",
                "/", "/inicio", "/home",
                "/js/**", "/css/**", "/favicon.ico"
            ).permitAll()
            .anyRequest().authenticated()
        );

        http.addFilterBefore(new ApiKeyFiltroBasico(API_KEY),
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
