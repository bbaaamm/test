package com.example.board.repository;

import com.example.board.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {
    //이메일로 회원 찾기(로그인, 중복체크용)
    Optional<Member> findByEmail(String email);
    //이메일 중복 확인
    boolean existsByEmail(String email);
}
