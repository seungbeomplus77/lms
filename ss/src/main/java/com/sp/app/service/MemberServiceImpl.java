package com.sp.app.service;

import org.springframework.stereotype.Service;

import com.sp.app.mapper.MemberMapper;
import com.sp.app.model.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberServiceImpl implements MemberService {

	private final MemberMapper mapper;

	@Override
	public Member findByLoginId(String loginId) {
		Member member = null;
		try {
			member = mapper.findByLoginId(loginId);
		} catch (Exception e) {
			log.info("findByLoginId : ", e);
		}
		return member;
	}

	@Override
	public Member findById(long memberId) {
		Member member = null;
		try {
			member = mapper.findById(memberId);
		} catch (Exception e) {
			log.info("findById : ", e);
		}
		return member;
	}

	@Override
	public int updateLastLoginAt(String loginId) {
		int result = 0;
		try {
			result = mapper.updateLastLoginAt(loginId);
		} catch (Exception e) {
			log.info("updateLastLoginAt : ", e);
		}
		return result;
	}

	@Override
	public int loginFailCount(String loginId) {
		int result = 0;
		try {
			result = mapper.loginFailCount(loginId);
		} catch (Exception e) {
			log.info("loginFailCount : ", e);
		}
		return result;
	}

	@Override
	public int resetLoginFailCount(String loginId) {
		int result = 0;
		try {
			result = mapper.resetLoginFailCount(loginId);
		} catch (Exception e) {
			log.info("resetLoginFailCount : ", e);
		}
		return result;
	}

}