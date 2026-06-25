package com.example.board.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiResponseDto<T> {
    private boolean success;
    //타입을 마음대로 갈아끼우기 위해 사용
    private T data;
    private String message;

    //{success, data, message}형식으로 통일
    //성공
    public static <T> ApiResponseDto<T> success(T data, String message){
        return new ApiResponseDto<>(true, data, message);
    }

    //실패
    public static <T> ApiResponseDto<T> fail(String message){
        return new ApiResponseDto<>(false, null, message);
    }
}
