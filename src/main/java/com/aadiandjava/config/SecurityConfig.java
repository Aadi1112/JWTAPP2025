package com.aadiandjava.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.aadiandjava.service.CustomUserDetailsService;
import com.aadiandjava.service.JWTFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	
	@Autowired
	JWTFilter filter;
	
	@Autowired
	CustomUserDetailsService customUserDetailsService;

	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public DaoAuthenticationProvider authenticationManager()
	{
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(customUserDetailsService);
		provider.setPasswordEncoder(encoder());
	   
		return provider;
		
	}
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration auth)
	{
		return auth.getAuthenticationManager();
	}
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)
	{
		http.csrf(csrf->csrf.disable());
		http.authorizeHttpRequests(req->{
			
			req.requestMatchers("/save","/authenticate").permitAll().
			anyRequest().
			authenticated();
		}).addFilterBefore(filter,
                UsernamePasswordAuthenticationFilter.class)
		
		.httpBasic(Customizer.withDefaults());
		
		return http.build();
	}
}
