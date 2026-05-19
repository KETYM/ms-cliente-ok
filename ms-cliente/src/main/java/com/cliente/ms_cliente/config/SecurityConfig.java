package com.cliente.ms_cliente.config;

import com.cliente.ms_cliente.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Cualquiera con token válido (ADMIN o EMPLEADO) puede listar o ver clientes
                        .requestMatchers(HttpMethod.GET, "/api/clientes/**").hasAnyAuthority("ADMIN", "EMPLEADO")
                        // Solo el ADMINISTRADOR puede crear, modificar o eliminar clientes
                        .requestMatchers(HttpMethod.POST, "/api/clientes/**").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/clientes/**").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/clientes/**").hasAuthority("ADMIN")
                        .anyRequest().authenticated()
                );

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}