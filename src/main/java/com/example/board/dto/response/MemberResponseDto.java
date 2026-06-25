package com.example.board.dto.response;

import com.example.board.entity.Member;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MemberResponseDto {
    //프론트에서 고유번호로 수정하고 뭐하고 해야돼서 필요함
    private Long id;
    private String email;
    private String nickname;
    private String role;

    //entity를 그대로 응답으로 내보내면 password유출됨
    //필요한 필드만 골라서 응답
    public static MemberResponseDto from(Member member){
        return new MemberResponseDto(
                member.getId(),
                member.getEmail(),
                member.getNickname(),
                member.getRole()
        );
    }
}
