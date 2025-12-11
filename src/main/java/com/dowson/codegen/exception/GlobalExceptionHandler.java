package com.dowson.codegen.exception;

import com.dowson.codegen.vo.Result;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理
 * 将常见的验证异常、业务异常以及运行时异常统一转换为 Result 返回，
 * 便于前后端统一约定与展示。
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理 @Valid 请求体的字段验证失败
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        for (var error : ex.getBindingResult().getAllErrors()) {
            String field = error instanceof FieldError ? ((FieldError) error).getField() : error.getObjectName();
            fieldErrors.put(field, error.getDefaultMessage());
        }
        log.warn("参数验证失败: {}", fieldErrors);
        return Result.failure(HttpStatus.BAD_REQUEST.value(), "参数验证失败", fieldErrors);
    }

    /**
     * 处理方法参数级别校验失败（如 @Validated + @RequestParam）
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public Result<Map<String, String>> handleConstraintViolation(ConstraintViolationException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getConstraintViolations().forEach(v -> fieldErrors.put(v.getPropertyPath().toString(), v.getMessage()));
        log.warn("约束验证失败: {}", fieldErrors);
        return Result.failure(HttpStatus.BAD_REQUEST.value(), "参数验证失败", fieldErrors);
    }

    /**
     * 处理受控的业务异常，直接回传 code 与 msg
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException ex) {
        log.info("业务异常: code={}, msg={}", ex.getCode(), ex.getMessage());
        return Result.failure(ex.getCode(), ex.getMessage());
    }

    /**
     * 处理运行时异常，归一为 500 错误
     */
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException ex) {
        log.error("运行时异常", ex);
        return Result.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), "业务处理异常");
    }

    /**
     * 兜底异常处理，避免堆栈泄露至前端
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleGenericException(Exception ex) {
        log.error("服务器内部错误", ex);
        return Result.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), "服务器内部错误，请稍后重试");
    }
}
