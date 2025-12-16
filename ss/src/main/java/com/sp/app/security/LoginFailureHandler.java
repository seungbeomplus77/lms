package com.sp.app.security;

import java.io.IOException;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;

import com.sp.app.service.MemberService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

/**
 * 로그인 실패 시 처리 핸들러
 * - 로그인 실패 횟수 증가
 * - 실패 사유별 메시지 전달
 */
@Slf4j
public class LoginFailureHandler extends SimpleUrlAuthenticationFailureHandler {

    private MemberService memberService;
    
    public void setMemberService(MemberService memberService) {
        this.memberService = memberService;
    }

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
                                        AuthenticationException exception) throws IOException, ServletException {
        
        String loginId = request.getParameter("loginId");
        String errorMsg = "아이디 또는 비밀번호가 올바르지 않습니다.";
        
        log.warn("로그인 실패: {}, 사유: {}", loginId, exception.getMessage());
        
        // 실패 사유별 메시지
        if (exception instanceof BadCredentialsException) {
            errorMsg = "아이디 또는 비밀번호가 올바르지 않습니다.";
        } else if (exception instanceof InternalAuthenticationServiceException) {
            errorMsg = "아이디 또는 비밀번호가 올바르지 않습니다.";
        } else if (exception instanceof LockedException) {
            errorMsg = "계정이 잠겼습니다. 관리자에게 문의하세요.";
        } else if (exception instanceof DisabledException) {
            errorMsg = "비활성화된 계정입니다. 관리자에게 문의하세요.";
        }
        
        // 로그인 실패 횟수 증가
        if (memberService != null && loginId != null && !loginId.isEmpty()) {
            try {
                memberService.loginFailCount(loginId);
            } catch (Exception e) {
                log.error("로그인 실패 횟수 증가 중 오류: {}", loginId, e);
            }
        }
        
        // 에러 메시지를 세션에 저장
        request.getSession().setAttribute("loginError", errorMsg);
        
        // 기본 실패 URL로 리다이렉트
        super.onAuthenticationFailure(request, response, exception);
    }
}