package com.dowson.codegen.exception;

import lombok.Getter;

/**
 * 业务异常
 * 在可预期的业务错误场景下抛出，便于前端按 code 与 msg 进行识别与提示。
 */
@Getter
public class BusinessException extends RuntimeException {
    private final int code;

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }
}
