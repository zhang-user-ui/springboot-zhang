package org.example.springmvcexamples.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.springmvcexamples.exception.Code;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResultVO {
    private int code;
    private String message;
    private Object data;

    private static final ResultVO EMPTY = ResultVO.builder()
            .code(200)
            .data(Map.of())
            .build();

    //无需返回数据
    public static ResultVO ok(){
        return EMPTY;
    }

    public static ResultVO success(Object data) {
        return ResultVO
                .builder()
                .code(200)
                .data(data)
                .build();
    }

    //通用异常
    public static ResultVO error(Code code) {
        return ResultVO
                .builder()
                .code(code.getCode())
                .message(code.getMessage())
                .build();

    }

    //手动添加异常
    public static ResultVO error(int code, String message) {
        return ResultVO
                .builder()
                .code(code)
                .message(message)
                .build();
    }

}
