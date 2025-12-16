package com.sp.app.model;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class Member {
	private int memberId;
    private String loginId; // 시큐리티의 Username으로 사용
    private String password; // 시큐리티의 Password로 사용 (암호화된 값)
    private String name;	// 이름
    private String role;     // 권한 (student, teacher, admin)
    private String status;   // 계정 상태 (active, inactive)
    private String phoneNumber; // 연락처 (SMS, 긴급 연락 등에 사용)
    private String email;       // 이메일 주소 (비밀번호 찾기, 알림 등에 사용)
    private LocalDateTime lastLoginAt; // 마지막 로그인 시각
    private int loginFailCount;      // 로그인 실패 횟수
    private LocalDateTime createdAt;	// 가입일시
    private LocalDateTime updatedAt;	// 수정일시
}
