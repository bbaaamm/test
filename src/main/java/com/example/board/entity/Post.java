package com.example.board.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "posts")

public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //본인엔티티,상대엔티티
    //많은 게시물을 한명의 유저가 작성할 수 있다.
    //일단 필요한 것 가져오고 나머지는 쓸 때 가져오겠다.
    @ManyToOne(fetch = FetchType.LAZY)
    //member의 id와 외래키 연결
    //member의 기본키를 참조한다.
    @JoinColumn(name = "member_id")
    //회원 정보와 연결
    private Member member;

    private String title;
    private String content;
    private Integer viewCount;

    @Column(name = "is_delete")
    private Boolean isDelete;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Post(Member member, String title, String content){
        this.member = member;
        this.title = title;
        this.content = content;
        this.viewCount = 0;
        this.isDelete = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void update(String title, String content){
        this.title = title;
        this.content = content;
        this.updatedAt = LocalDateTime.now();
    }

    public void increaseViewCount(){
        this.viewCount++;
    }

    //삭제 처리(실제 삭제 아님)
    public void delete(){
        this.isDelete = true;
        this.updatedAt = LocalDateTime.now();
    }

}
