package com.example.board.controller;

import com.example.board.dto.request.LoginRequestDto;
import com.example.board.dto.request.SignupRequestDto;
import com.example.board.dto.response.ApiResponseDto;
import com.example.board.dto.response.LoginResponseDto;
import com.example.board.dto.response.MemberResponseDto;
import com.example.board.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//final 필드나 NonNull이 붙은 필드 생성자를 자동으로 만들어줌
@RequiredArgsConstructor
@RequestMapping("/api")
public class AuthController {
    private final AuthService authService;

    //회원가입
    @PostMapping("/auth/signup")
    public ResponseEntity<ApiResponseDto<Void>> signup(@RequestBody SignupRequestDto dto){
        authService.signup(dto);
        return ResponseEntity.ok(ApiResponseDto.success(null, "회원가입 성공"));
    }

    //로그인
    @PostMapping("/auth/login")
    public ResponseEntity<ApiResponseDto<LoginResponseDto>> login(@RequestBody LoginRequestDto dto){
        LoginResponseDto response = authService.login(dto);
        //토큰 보냄
        return ResponseEntity.ok(ApiResponseDto.success(response, "로그인 성공"));
    }

    //내 정보 조회
    @GetMapping("/members/me")
    public ResponseEntity<ApiResponseDto<MemberResponseDto>> getMe(
            @RequestHeader("Authorization") String authHeader){
        String token = authHeader.replace("Bearer ", "");
        MemberResponseDto response = authService.getMe(token);
        return ResponseEntity.ok(ApiResponseDto.success(response, "내 정보 조회 성공"));
    }
}
