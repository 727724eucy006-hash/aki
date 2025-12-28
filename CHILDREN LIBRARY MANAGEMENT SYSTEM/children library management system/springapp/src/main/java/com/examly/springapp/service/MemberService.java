package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import com.examly.springapp.model.Member;

public interface MemberService {
    Member save(Member member);
    List<Member> findAll();
    Optional<Member> findById(Long id);
    Member update(Long id, Member member);
    List<Member> findByPhone(String phone);
    List<Member> findByEmail(String email);
}
