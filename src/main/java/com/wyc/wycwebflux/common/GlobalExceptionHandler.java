package com.wyc.wycwebflux.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

/**
 * 全局异常处理
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 业务异常
    @ExceptionHandler(BizException.class)
    public Mono<ServerResponse> handleBizException(BizException e) {
        Result<Object> result = Result.fail(e.getCode(), e.getMsg());
        return ServerResponse.status(HttpStatus.OK)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(result);
    }

    // 通用异常
    @ExceptionHandler(Exception.class)
    public Mono<ServerResponse> handleException(Exception e) {
        Result<Object> result = Result.fail("系统异常：" + e.getMessage());
        return ServerResponse.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(result);
    }


}
