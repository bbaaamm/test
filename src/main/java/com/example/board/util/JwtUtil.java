package com.example.board.util;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    //yml에서 써놨음
    @Value("${jwt.secret}")
    private String secretKey;

    private final long EXPIRATION = 1000*60*60; //1시간

    //토큰 생성
    public String generateToken(String email){
        return Jwts.builder()
                //이 토큰의 주인이 누군지 사용자 정보 저장
                .setSubject(email)
                //토큰 발행된 시간을 기록
                .setIssuedAt(new Date())
                //만료 시간 설정
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                //인증 방법 설정
                .signWith(SignatureAlgorithm.HS256, secretKey.getBytes())
                //생성
                .compact();
    }

    //토큰에서 이메일 추출
    public String getEmail(String token){
        return Jwts.parser()
                //서명 검증용 키 설정
                .setSigningKey(secretKey.getBytes())
                //실제 토큰 검증
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    //토큰 유효성 검사
    public boolean validateToken(String token){
        try{
           Jwts.parser().setSigningKey(secretKey.getBytes()).parseClaimsJws(token);
           return true;
        } catch(Exception e){
            return false;
        }
    }
}
