package com.sp.app.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sp.app.model.Member;
import com.sp.app.service.MemberService;

import lombok.RequiredArgsConstructor;

/**
 * Spring Security의 UserDetailsService 구현
 * 로그인 시 사용자 정보를 DB에서 조회하는 역할
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

	private final MemberService memberService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// 1. DB에서 loginId로 회원 정보 조회
		Member member = memberService.findByLoginId(username);
		
		if (member == null) {
			throw new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + username);
		}
		
		// 2. 권한 리스트 생성
		List<String> authorities = new ArrayList<>();
		authorities.add(member.getRole()); // "student", "teacher", "admin"
		
		// 3. UserDetails 객체 생성 및 반환
		return toUserDetails(member, authorities);
	}

	/**
	 * Member를 UserDetails로 변환
	 */
	private UserDetails toUserDetails(Member member, List<String> authorities) {
	    // DB의 role을 대문자로 변환
	    String role = member.getRole().toUpperCase();
	    
	    return User.builder()
	            .username(member.getLoginId())
	            .password(member.getPassword())
	            .roles(role)
	            .accountLocked(member.getLoginFailCount() >= 5)
	            .disabled(!"active".equalsIgnoreCase(member.getStatus()))
	            .build();
	}
}