package com.sp.app.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;

import com.sp.app.service.MemberService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LoginSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

    private MemberService memberService;
    
    public void setMemberService(MemberService memberService) {
        this.memberService = memberService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws ServletException, IOException {
        
        String loginId = authentication.getName();
        log.info("로그인 성공: {}", loginId);
        
        // 마지막 로그인 시각 업데이트 및 로그인 실패 횟수 초기화
        if (memberService != null) {
            try {
                memberService.updateLastLoginAt(loginId);
                memberService.resetLoginFailCount(loginId);
            } catch (Exception e) {
                log.error("로그인 후 처리 중 오류: {}", loginId, e);
            }
        }
        
        // 아이디 저장 처리
        String saveId = request.getParameter("saveId");
        if (saveId != null) {
            // 체크박스 체크 시 - 쿠키 저장 (30일)
            Cookie cookie = new Cookie("savedLoginId", loginId);
            cookie.setMaxAge(30 * 24 * 60 * 60); // 30일
            cookie.setPath("/");
            response.addCookie(cookie);
        } else {
            // 체크박스 해제 시 - 쿠키 삭제
            Cookie cookie = new Cookie("savedLoginId", "");
            cookie.setMaxAge(0);
            cookie.setPath("/");
            response.addCookie(cookie);
        }
        
        // 권한에 따라 리다이렉트
        String targetUrl = determineTargetUrl(authentication);
        log.info("리다이렉트 경로: {}", targetUrl);
        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }

    private String determineTargetUrl(Authentication authentication) {
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String role = authority.getAuthority();
            
            if (role.equals("ROLE_ADMIN")) {
                return "/admin/dashboard";
            } else if (role.equals("ROLE_TEACHER")) {
                return "/teacher/dashboard";
            } else if (role.equals("ROLE_STUDENT")) {
                return "/student/dashboard";
            }
        }
        
        return getDefaultTargetUrl();
    }
}