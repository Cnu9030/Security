package security.demo.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

import security.demo.service.customUserDetailsService;
//
//@Configuration
//@EnableWebSecurity
//public class WebSecurityConfig {
//	
////	private final JwtAuthFilter jwtAuthFilter;
////	
////	public WebSecurityConfig( JwtAuthFilter jwtAuthFilter) {
////		// TODO Auto-generated constructor stub
////		this.jwtAuthFilter = jwtAuthFilter;
////	}
////
////
//////    @Bean
//////    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)throws Exception {
//////        return httpSecurity
//////        .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**")
//////        		)
//////        .sessionManagement(sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
//////        .authorizeHttpRequests(auth -> auth
//////            .requestMatchers("/auth/**", "/h2-console/**").permitAll()
//////            .anyRequest().authenticated()
//////        )
//////        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
//////        .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()))
//////        .build();
//////    }
////	
////	@Bean
////	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
////
////	    return http
////	        .csrf(csrf -> csrf
////	            .ignoringRequestMatchers("/h2-console/**")
////	        )
////
////	        .authorizeHttpRequests(auth -> auth
////	            .requestMatchers("/auth/**", "/h2-console/**").permitAll()
////	            .anyRequest().authenticated()
////	        )
////
////	        .headers(headers ->
////	            headers.frameOptions(frame -> frame.sameOrigin())
////	        )
////
////	        .sessionManagement(session ->
////	            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
////	        )
////
////	        .addFilterBefore(jwtAuthFilter,
////	            UsernamePasswordAuthenticationFilter.class)
////
////	        .build();
////	}
//
//}


@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public WebSecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

            // Disable CSRF for H2
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            )

            // Allow H2 + Auth
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/auth/**",
                    "/h2-console/**",
                    "/h2-console"
                ).permitAll()

                .anyRequest().authenticated()
            )

            // Required for H2 iframe
            .headers(headers ->
                headers.frameOptions(frame -> frame.sameOrigin())
            )

            // JWT = Stateless
            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            // JWT filter
            .addFilterBefore(
                jwtAuthFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}

