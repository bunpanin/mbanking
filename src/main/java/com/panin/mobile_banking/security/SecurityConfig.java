package com.panin.mobile_banking.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.beans.factory.annotation.Qualifier;
import lombok.RequiredArgsConstructor;

// -----------------------------------------  Centralized Config ---------------------------------------------------
@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
// if you want config method security you need @EnableMethodSecurity 

public class SecurityConfig {
    // private final JwtAuthenticationProvider jwtAuthenticationProvider;

    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    // SecurityConfig(JwtAuthenticationProvider jwtAuthenticationProvider) {
    //     this.jwtAuthenticationProvider = jwtAuthenticationProvider;
    // }

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter(){
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        return converter;
    }

    @Bean
    JwtAuthenticationProvider jwtAuthenticationProvider(@Qualifier("jwtDecoderRefreshToken") JwtDecoder jwtDecoderRefreshToken){
        JwtAuthenticationProvider provider = new JwtAuthenticationProvider(jwtDecoderRefreshToken);
        provider.setJwtAuthenticationConverter(jwtAuthenticationConverter());
        return provider;
    }

    // this function check with database
    @Bean
    DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider auth = new DaoAuthenticationProvider();
        auth.setUserDetailsService(userDetailsService);
        auth.setPasswordEncoder(passwordEncoder);
        return auth;
    }

    @Bean
    SecurityFilterChain configFilterChain(HttpSecurity http)throws Exception{
        // Protect Routes 
        // http.authorizeHttpRequests(endpoint -> endpoint
        // .requestMatchers(HttpMethod.GET, "/api/v1/card-type").permitAll()
        // .requestMatchers(HttpMethod.GET,"/api/v1/account-types").permitAll()
        // .requestMatchers(HttpMethod.POST ,"/api/v1/users").hasRole("MANAGER")
        // .requestMatchers(HttpMethod.DELETE, "/api/v1/users").hasAnyRole("MANAGER","ADMIN")
        // .anyRequest()
        // .authenticated());
        // -------------------------- Basic Security ---------------------------------
        // Security Mechanism
        // http.httpBasic(Customizer.withDefaults());
        // -------------------------- JWT Security ---------------------------------
        http.oauth2ResourceServer(oauth2 -> oauth2
            .jwt(jwtConfigurer -> jwtConfigurer
                .jwtAuthenticationConverter(jwtAuthenticationConverter()))
        );
        // http.oauth2ResourceServer(oatuh2 -> oatuh2
        //     .jwt(Customizer.withDefaults())
        // );



        // Disable CSRF token
        http.csrf(token -> token.disable());

        // Make Api stless
        http.sessionManagement(session -> session
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );
        return http.build();

    }
    
}
