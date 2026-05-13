package com.wyc.wycwebflux.handler;

import com.wyc.wycwebflux.common.BizException;
import com.wyc.wycwebflux.common.Result;
import com.wyc.wycwebflux.entity.User;
import com.wyc.wycwebflux.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserHandler {

    private final UserService userService;

    // 新增
    public Mono<ServerResponse> create(ServerRequest request) {
        Mono<User> userMono = request.bodyToMono(User.class);
        return userMono.flatMap(userService::save)
                .map(Result::success)
                .flatMap(res -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(res));
    }

    // 根据ID查询
    public Mono<ServerResponse> getById(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return userService.findById(id)
                .switchIfEmpty(Mono.error(new BizException(404, "用户不存在")))
                .map(Result::success)
                .flatMap(res -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(res));
    }

    // 查询全部
    public Mono<ServerResponse> list(ServerRequest request) {
        Flux<User> flux = userService.findAll();
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(flux, User.class);
    }

    // 模糊查询
    public Mono<ServerResponse> search(ServerRequest request) {
        String username = request.queryParam("username").orElse("");
        Flux<User> flux = userService.findByUsername(username);
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(flux, User.class);
    }

    // 更新
    public Mono<ServerResponse> update(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        Mono<User> userMono = request.bodyToMono(User.class);
        return userMono.flatMap(user -> userService.update(id, user))
                .map(Result::success)
                .flatMap(res -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(res));
    }

    // 删除
    public Mono<ServerResponse> delete(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return userService.delete(id)
                .then(Mono.just(Result.success()))
                .flatMap(res -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(res));
    }


}
