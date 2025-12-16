package com.sp.app.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.sp.app.model.Member;

@Mapper
public interface MemberMapper {
	public Member findByLoginId(String loginId); // loginId로 회원 정보 조회 (Spring Security 로그인용)
	public Member findById(long memberId); // memberId로 회원 정보 조회
	public int updateLastLoginAt(String loginId); // 마지막 로그인 시각 업데이트
	public int loginFailCount(String loginId); // 로그인 실패 횟수 증가
	public int resetLoginFailCount(String loginId); // 로그인 실패 횟수 초기화
}
