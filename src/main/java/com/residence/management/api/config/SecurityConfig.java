package com.residence.management.api.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.residence.management.api.service.UserAccountService;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    private final JwtRequestFilter jwtRequestFilter;
    private final UserAccountService userAccountService;

    public SecurityConfig(JwtRequestFilter jwtRequestFilter, UserAccountService userAccountService) {
        this.jwtRequestFilter = jwtRequestFilter;
        this.userAccountService = userAccountService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userAccountService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // --- BEAN CẤU HÌNH CORS (ĐƯỢC GIỮ LẠI VÀ LÀ CẤU HÌNH DUY NHẤT) ---
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // Cập nhật các domain của frontend (thêm cả cổng nếu khác biệt)
        configuration.setAllowedOrigins(List.of(
            "http://127.0.0.1:5500", 
            "http://localhost:9090",
            "http://localhost:9090" // Nếu frontend chạy trên 8080 trong dev
            // Thêm các domain production khác khi deploy
        ));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", configuration); // Áp dụng cho các API
        
        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource())) // Sử dụng cấu hình CORS đã định nghĩa
            .csrf(csrf -> csrf.disable()) // Vô hiệu hóa CSRF cho API stateless
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // API stateless
            .exceptionHandling(exception -> exception.authenticationEntryPoint( // Xử lý lỗi xác thực
                    (request, response, authException) -> 
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized")
                )
            )
            .authorizeHttpRequests(authorize -> authorize
                // Cho phép truy cập public các file tĩnh và trang chủ
                .requestMatchers(
                    "/", 
                    "/index.html", 
                    "/fpt-login.html", // Cần cho phép trang login HTML
                    "/frontend/**", 
                    "/css/**", 
                    "/js/**", 
                    "/images/**"
                ).permitAll()

                // Cho phép API đăng nhập
                .requestMatchers("/api/authenticate").permitAll() // Sử dụng requestMatchers

                // Các request khác yêu cầu xác thực
                .anyRequest().authenticated()
            )
            .authenticationProvider(authenticationProvider()) // Đăng ký AuthenticationProvider
            .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class); // Thêm bộ lọc JWT

        return http.build();
    }   
}