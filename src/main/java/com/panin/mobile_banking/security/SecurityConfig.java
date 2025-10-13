package com.panin.mobile_banking.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import lombok.RequiredArgsConstructor;

// -----------------------------------------  Centralized Config ---------------------------------------------------

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
// if you want config method security you need @EnableMethodSecurity 

public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    // this function check with database
    DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider auth = new DaoAuthenticationProvider();
        auth.setUserDetailsService(userDetailsService);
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


        // http.authorizeHttpRequests((authorize)-> authorize
        //     .anyRequest()
        //     .authenticated()
        // );

        // -------------------------- Basic Security ---------------------------------

        // Security Mechanism
        // http.httpBasic(Customizer.withDefaults());
        // -------------------------- JWT Security ---------------------------------

        // http.oauth2ResourceServer(oauth2 -> oauth2
        //     .jwt(jwtConfigurer -> jwtConfigurer.jwtAuthenticationConverter(jw))
        // )

        http.oauth2ResourceServer(oatuh2 -> oatuh2
            .jwt(Customizer.withDefaults())
        );



        // Disable CSRF token
        http.csrf(token -> token.disable());

        // Make Api stless
        http.sessionManagement(session -> session
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );
        return http.build();

    }
    
}
