/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 *
 * @author Korisnik
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())  //  isključi CSRF da POST i PUT rade
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()  //  dozvoli sve bez autentifikacije
            )
            .formLogin(form -> form.disable()) //  isključi login formu
            .httpBasic(basic -> basic.disable()); // isključi basic auth
        return http.build();
    }
}
