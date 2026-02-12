//package com.example.ERP;
// 
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
// 
//// IMPORTANT: This is the correct static import for withDefaults()
//import static org.springframework.security.config.Customizer.withDefaults;
// 
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity // Required for @PreAuthorize in your StudentService
//public class SecurityConfig {
// 
//    private CustomUserDetailsService customUserDetailsService;
// 
//    // Constructor injection is preferred over @Autowired
//    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
//        this.customUserDetailsService = customUserDetailsService;
//    }
// 
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//            .csrf(csrf -> csrf.disable()) // Disable CSRF for testing/APIs
//            .authorizeHttpRequests(auth -> auth
//                // Restrict data modification to ADMIN
//                .requestMatchers(HttpMethod.POST, "/api/**").hasRole("ADMIN")
//                .requestMatchers(HttpMethod.PUT, "/api/**").hasRole("ADMIN")
//                .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN")
//                // Allow GET for both STUDENT/ADMIN (Service layer handles the self-view logic)
//                .anyRequest().authenticated()
//            )
//            .httpBasic(withDefaults()) // Enables Basic Auth
//            .userDetailsService(customUserDetailsService); // Link your Neo4j user lookup
// 
//        return http.build();
//    }
// 
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//}
// 