package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepo repo;
    
    @Override
    public Member save(Member member) {
        return repo.save(member);
    }
    
    @Override
    public List<Member> findAll() {
        return repo.findAll();
    }
    
    @Override
    public Optional<Member> findById(Long id) {
        return repo.findById(id);
    }
    
    @Override
    public Member update(Long id, Member member) {
        Member existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found"));
        existing.setName(member.getName());
        existing.setPhone(member.getPhone());
        existing.setEmail(member.getEmail());
        return repo.save(existing);
    }
    
    @Override
    public List<Member> findByPhone(String phone) {
        return repo.findByPhone(phone);
    }
    
    @Override
    public List<Member> findByEmail(String email) {
        return repo.findByEmail(email);
    }
}
