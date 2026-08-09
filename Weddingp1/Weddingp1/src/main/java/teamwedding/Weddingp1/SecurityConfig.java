package teamwedding.Weddingp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;


    // ==========================================
    // SECURITY CONFIGURATION
    // ==========================================

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http

                // Disable CSRF for REST API
                .csrf(csrf -> csrf.disable())


                // CORS Configuration
                .cors(cors -> cors.configurationSource(
                        corsConfigurationSource()
                ))


                // ==========================================
                // API AUTHORIZATION
                // ==========================================

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/User11/login",
                                "/User11/insert"
                        ).permitAll()

                        // Users
                        .requestMatchers(
                                "/User11/**"
                        ).permitAll()


                        // AI Theme
                        .requestMatchers(
                                "/ai-theme/**"
                        ).permitAll()


                        // Wedding
                        .requestMatchers(
                                "/Wedding/**"
                        ).permitAll()


                        // Guests
                        .requestMatchers(
                                "/Guest/**"
                        ).permitAll()


                        // Vendors
                        .requestMatchers(
                                "/Vendor/**"
                        ).permitAll()


                        // Bookings
                        .requestMatchers(
                                "/Booking/**"
                        ).permitAll()


                        // Food
                        .requestMatchers(
                                "/Food/**"
                        ).permitAll()


                        // Budget
                        .requestMatchers(
                                "/Budget/**"
                        ).permitAll()


                        // Expenses
                        .requestMatchers(
                                "/Expenses/**"
                        ).permitAll()


                        // Themes
                        .requestMatchers(
                                "/themes/**"
                        ).permitAll()


                        // Feedback
                        .requestMatchers(
                                "/Feedback/**"
                        ).permitAll()


                        // Everything else
                        .anyRequest()
                        .permitAll()
                )


                // Disable browser login popup
                .formLogin(form -> form.disable())


                // Disable HTTP Basic authentication
                .httpBasic(httpBasic -> httpBasic.disable());


        return http.build();
    }


    // ==========================================
    // PASSWORD ENCODER
    // ==========================================

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }


    // ==========================================
    // AUTHENTICATION PROVIDER
    // ==========================================

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(
                        userDetailsService
                );

        provider.setPasswordEncoder(
                passwordEncoder()
        );

        return provider;
    }


    // ==========================================
    // AUTHENTICATION MANAGER
    // ==========================================

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration
                .getAuthenticationManager();
    }


    // ==========================================
    // CORS CONFIGURATION
    // ==========================================

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();


        configuration.setAllowedOrigins(
                List.of(
                        "http://localhost:3000"
                )
        );


        configuration.setAllowedMethods(
                List.of(
                        "GET",
                        "POST",
                        "PUT",
                        "DELETE",
                        "OPTIONS"
                )
        );


        configuration.setAllowedHeaders(
                List.of("*")
        );


        configuration.setAllowCredentials(true);


        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();


        source.registerCorsConfiguration(
                "/**",
                configuration
        );


        return source;
    }
}