package com.example.board.service;

import com.example.board.dto.request.PostRequestDto;
import com.example.board.dto.response.PostResponseDto;
import com.example.board.entity.Member;
import com.example.board.entity.Post;
import com.example.board.repository.MemberRepository;
import com.example.board.repository.PostRepository;
import com.example.board.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final MemberRepository memberRepository;
    private final JwtUtil jwtUtil;

    //게시글 목록
    public List<PostResponseDto> getPosts(){
        return postRepository.findByIsDeleteFalseOrderByCreatedAtDesc()
                .stream()
                .map(PostResponseDto::from)
                .collect(Collectors.toList());
    }

    //게시글 상세 조회
    public PostResponseDto getPost(Long id){
        Post post = findActivePost(id);
        //조회수 올리기
        post.increaseViewCount();
        //조회수 오른거 반영
        postRepository.save(post);
        return PostResponseDto.from(post);
    }

    //게시글 작성
    public PostResponseDto createPost(String token, PostRequestDto dto){
        Member member = getMemberByToken(token);
        Post post = new Post(member, dto.getTitle(), dto.getContent());
        postRepository.save(post);
        return PostResponseDto.from(post);
    }

    //게시글 수정
    public PostResponseDto updatePost(Long id, String token, PostRequestDto dto){
        Post post = findActivePost(id);
        checkAutor(post, token);
        post.update(dto.getTitle(), dto.getContent());
        postRepository.save(post);
        return PostResponseDto.from(post);
    }

    //게시글 삭제 (isDelete = true)
    public void deletePost(Long id, String token){
        Post post = findActivePost(id);
        checkAutor(post, token);
        post.delete();
        postRepository.save(post);
    }

    // 공통 메서드: 삭제 안 된 게시글 조회
    private Post findActivePost(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다."));
        if (post.getIsDelete()) {
            throw new IllegalArgumentException("삭제된 게시글입니다.");
        }
        return post;
    }

    // 공통 메서드 : 토큰으로 회원 조회
    private Member getMemberByToken(String token){
        String email = jwtUtil.getEmail(token);
        return memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
    }

    // 공통 메서드 : 작성자 본인 확인
    private void checkAutor(Post post, String token){
        Member member = getMemberByToken(token);
        if(!post.getMember().getId().equals(member.getId())){
            throw new IllegalArgumentException("본인의 게시글만 수정/삭제할 수 있습니다.");
        }
    }
}
