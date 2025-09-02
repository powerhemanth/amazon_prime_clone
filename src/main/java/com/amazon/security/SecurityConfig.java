package com.amazon.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.amazon.model.User;
import com.amazon.repositories.UserRepository;
import static org.springframework.http.HttpMethod.GET;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
//
    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private UserDetailsService userDetailsService;

	

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        .csrf(Customizer->Customizer.disable())
        
        .cors(Customizer.withDefaults())
      
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/user/login","/register","/csrf").permitAll()
              
               
                .anyRequest().authenticated() // Protect all other endpoints
            )
            .formLogin(Customizer.withDefaults())
            .httpBasic(Customizer.withDefaults())
            .logout(logout -> logout.permitAll())
           // Stateless for APIs
          
            .addFilterAfter(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            	.sessionManagement(ses->ses.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            	.sessionManagement(ses->ses.disable());
        			
        return http.build();
    }

    @Bean
    public AuthenticationProvider aauthenticationProvider() {
    	
    	DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
    	provider.setPasswordEncoder(new BCryptPasswordEncoder());
    	provider.setUserDetailsService(userDetailsService);
    	
    	return provider;
    	
    }
   
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
    	
    	return config.getAuthenticationManager();
    }
   
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

