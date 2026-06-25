package com.example.board.service;

import com.example.board.dto.request.LoginRequestDto;
import com.example.board.dto.request.SignupRequestDto;
import com.example.board.dto.response.LoginResponseDto;
import com.example.board.dto.response.MemberResponseDto;
import com.example.board.entity.Member;
import com.example.board.repository.MemberRepository;
import com.example.board.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final MemberRepository memberRepository;
    private final JwtUtil jwtUtil;

    //회원가입
    public void signup(SignupRequestDto dto){
        if(memberRepository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다");
        }

        Member member = new Member(dto.getEmail(), dto.getPassword(), dto.getNickname());
        memberRepository.save(member);

    }

    //로그인
    public LoginResponseDto login(LoginRequestDto dto){
        Member member = memberRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 이메일입니다."));
        if(!member.getPassword().equals(dto.getPassword())){
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        //이메일로 토큰 만들어줌
        String token = jwtUtil.generateToken(member.getEmail());
        return new LoginResponseDto(token, MemberResponseDto.from(member));
    }

    //내 정보 조회
    public MemberResponseDto getMe(String token){
        String email = jwtUtil.getEmail(token);
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
        return MemberResponseDto.from(member);

    }
}
