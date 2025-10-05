package com.wickhappenblog.blog;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    //This security added to allow using API from Postman
 @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable() // disable CSRF for Postman testing
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/posts").permitAll()        // GET posts public
                .requestMatchers("/api/posts/**").authenticated() // POST/PUT/DELETE protected
            )
            .httpBasic(); // enable Basic Auth
        return http.build();
    }
}
