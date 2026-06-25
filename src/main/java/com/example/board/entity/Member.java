package com.example.board.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

//ddddddddddddd
@Entity
@Getter
@NoArgsConstructor
//디비에 저장된 테이블 이름 명시
@Table(name = "members")

public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String password;
    private String nickname;
    private String role;
    //이 데이터가 삭제된 데이터인지 아닌지 구별. 처음엔 삭제되지 않은 상태(false)
    @Column(name = "is_delete")
    private Boolean isDelete;
    //만든 시간
    //@Column(name = "created_at") 자동으로 맵핑된다고 한다.
    private LocalDateTime createdAt;
    //업데이트 된 시간
    //@Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Builder
    //id, creatAt, updateAt, isDelete는 디비에서 생성해주기 때문에 생성자에 넣지 않는다
    public Member(String email, String password, String nickname){
        this.email = email;
        this.password = password;
        this.nickname = nickname;
        this.role = "USER";
        //sql에서도 하고 여기서도 false해두는 안전장치
        this.isDelete = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }


}
