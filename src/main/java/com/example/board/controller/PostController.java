package com.example.board.controller;

import com.example.board.dto.request.PostRequestDto;
import com.example.board.dto.response.ApiResponseDto;
import com.example.board.dto.response.PostResponseDto;
import com.example.board.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    //게시글 목록 조회
    @GetMapping
    //ResponseEntity : 응답상태, 데이터를 넘겨주기 위한 리턴 타입
    public ResponseEntity<ApiResponseDto<List<PostResponseDto>>> getPosts(){
        return ResponseEntity.ok(ApiResponseDto.success(postService.getPosts(), "게시글 목록 조회 성공"));

    }

    //게시글 상세 조회
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<PostResponseDto>> getPost(@PathVariable Long id){
        return ResponseEntity.ok(ApiResponseDto.success(postService.getPost(id), "게시글 상세 조회 성공"));
    }

    //게시글 작성
    @PostMapping
    public ResponseEntity<ApiResponseDto<PostResponseDto>> creatPost(
            //authorization이름 가진 값 꺼내옴. 주로 JWT토큰이 딸려옴
            @RequestHeader("Authorization") String authHeader,
            //사용자가 작성한 제목, 내용 JSON을 dto로 받아옴
            @RequestBody PostRequestDto dto){
        //토큰 앞에 Bearer지우기
        String token = authHeader.replace("Bearer", "");
        return ResponseEntity.ok(ApiResponseDto.success(postService.createPost(token, dto), "게시글 작성 성공"));
    }

    //게시글 수정
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponseDto<PostResponseDto>> updatePost(
            //경로에서 id값만 뺌
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader,
            @RequestBody PostRequestDto dto){
        String token = authHeader.replace("Bearer", "");
        return ResponseEntity.ok(ApiResponseDto.success(postService.updatePost(id, token, dto), "게시글 수정 성공"));
    }

    //게시글 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> deletePost(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader){
        String token = authHeader.replace("Bearer", "");
        postService.deletePost(id, token);
        return ResponseEntity.ok(ApiResponseDto.success(null, "게시글 삭제 성공"));
    }

}
