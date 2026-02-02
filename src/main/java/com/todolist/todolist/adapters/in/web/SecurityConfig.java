package com.todolist.todolist.adapters.in.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad mínima para desarrollo/estudio.
 * Permite acceso libre al API y a la consola H2.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Para APIs REST en desarrollo (Postman), se suele deshabilitar CSRF.
                .csrf(csrf -> csrf.disable())

                // Permitir H2 Console (usa frames)
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))

                // Autorizar rutas
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/api/**").permitAll()
                        .anyRequest().authenticated()
                )

                // Si quieres evitar popups de basic auth, puedes dejarlo desactivado.
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}