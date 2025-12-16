package com.sp.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class LoginController {

	/**
	 * 메인 페이지 = 로그인 페이지
	 */
	@GetMapping("/")
	public String index(
			@RequestParam(value = "error", required = false) String error,
			@RequestParam(value = "logout", required = false) String logout,
			Model model) {
		
		if (error != null) {
			model.addAttribute("errorMsg", "아이디 또는 비밀번호가 올바르지 않습니다.");
		}
		
		if (logout != null) {
			model.addAttribute("logoutMsg", "로그아웃 되었습니다.");
		}
		
		return "login";
	}
	
	/**
	 * 로그인 페이지
	 */
	@GetMapping("/login")
	public String loginPage(
			@RequestParam(value = "error", required = false) String error,
			@RequestParam(value = "logout", required = false) String logout,
			Model model) {
		
		if (error != null) {
			model.addAttribute("errorMsg", "아이디 또는 비밀번호가 올바르지 않습니다.");
		}
		
		if (logout != null) {
			model.addAttribute("logoutMsg", "로그아웃 되었습니다.");
		}
		
		return "login";
	}
	
	/**
	 * 로그인 성공 후 권한별로 리다이렉트
	 */
	@GetMapping("/home")
	public String home(Authentication authentication) {
		if (authentication != null) {
			String loginId = authentication.getName();
			
			// 권한 확인하여 각 대시보드로 리다이렉트
			for (GrantedAuthority authority : authentication.getAuthorities()) {
				String role = authority.getAuthority();
				log.info("로그인 사용자: {}, 권한: {}", loginId, role);
				
				if (role.equals("ROLE_ADMIN")) {
					return "redirect:/admin/dashboard";
				} else if (role.equals("ROLE_TEACHER")) {
					return "redirect:/teacher/dashboard";
				} else if (role.equals("ROLE_STUDENT")) {
					return "redirect:/student/dashboard";
				}
			}
		}
		
		// 권한이 없으면 로그인 페이지로
		return "redirect:/login";
	}
	
	/**
	 * 관리자 대시보드
	 */
	@GetMapping("/admin/dashboard")
	public String adminDashboard(Authentication authentication, Model model) {
		model.addAttribute("username", authentication.getName());
		return "admin/dashboard";
	}
	
	/**
	 * 교사 대시보드
	 */
	@GetMapping("/teacher/dashboard")
	public String teacherDashboard(Authentication authentication, Model model) {
		model.addAttribute("username", authentication.getName());
		return "teacher/dashboard";
	}
	
	/**
	 * 학생 대시보드
	 */
	@GetMapping("/student/dashboard")
	public String studentDashboard(Authentication authentication, Model model) {
		model.addAttribute("username", authentication.getName());
		return "student/dashboard";
	}
}