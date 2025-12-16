package com.sp.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.sp.app.security.LoginFailureHandler;
import com.sp.app.security.LoginSuccessHandler;
import com.sp.app.service.MemberService;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SpringSecurityConfig {

    private final MemberService memberService;

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        
        // 정적 자원 및 공개 URI
        String[] excludeUri = {
            "/", "/login", "/register",
            "/css/**", "/js/**", "/images/**", "/index.jsp",
            "/favicon.ico", "/error", "/WEB-INF/views/**", "/favicon.ico", "/dist/**"
        };

        http.csrf(AbstractHttpConfigurer::disable);

        // 권한에 따른 URL 접근 제어
        http.authorizeHttpRequests(authorize -> authorize
            // 정적 자원 및 로그인 페이지는 모두 permitAll()
            .requestMatchers(excludeUri).permitAll()
            // 권한별 접근 규칙
            .requestMatchers("/admin/**").hasRole("ADMIN")
            .requestMatchers("/teacher/**").hasAnyRole("TEACHER", "ADMIN")
            .requestMatchers("/student/**").hasAnyRole("STUDENT", "TEACHER", "ADMIN")
            // 그 외의 요청은 인증된 사용자만 접근
            .anyRequest().authenticated()
        );

        // 로그인 설정
        http.formLogin(login -> login
            .loginPage("/login")                    // GET: 로그인 페이지
            .loginProcessingUrl("/login")           // POST: 로그인 처리
            .usernameParameter("loginId")
            .passwordParameter("password")
            .successHandler(loginSuccessHandler())  // 성공 핸들러
            .failureHandler(loginFailureHandler())  // 실패 핸들러
            .permitAll()
        );

        // 로그아웃 설정
        http.logout(logout -> logout
            .logoutUrl("/logout")
            .invalidateHttpSession(true)
            .deleteCookies("JSESSIONID")
            .logoutSuccessUrl("/login?logout=true")
            .permitAll()
        );

        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 로그인 성공 핸들러
     */
    @Bean
    LoginSuccessHandler loginSuccessHandler() {
        LoginSuccessHandler handler = new LoginSuccessHandler();
        handler.setMemberService(memberService);
        handler.setDefaultTargetUrl("/login");
        return handler;
    }

    /**
     * 로그인 실패 핸들러
     */
    @Bean
    LoginFailureHandler loginFailureHandler() {
        LoginFailureHandler handler = new LoginFailureHandler();
        handler.setMemberService(memberService);
        handler.setDefaultFailureUrl("/login?error=true");
        return handler;
    }
}