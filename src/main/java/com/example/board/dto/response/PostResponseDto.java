package com.example.board.dto.response;

import com.example.board.entity.Post;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.format.DateTimeFormatter;

@Getter
@AllArgsConstructor
public class PostResponseDto {
    private Long id;
    private String title;
    private String content;
    //member에서 꺼낸 작성자 닉네임
    private String writerNickname;
    private Integer viewCount;
    private String CreatedAt;
    private String updatedAt;

    public static PostResponseDto from(Post post){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return new PostResponseDto(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getMember().getNickname(),
                post.getViewCount(),
                post.getCreatedAt().format(formatter),
                post.getUpdatedAt().format(formatter)
        );
    }
}
