package com.wyc.wycwebflux.controller;

import com.wyc.wycwebflux.entity.User;
import com.wyc.wycwebflux.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 新增
    @PostMapping
    public Mono<User> create(@RequestBody Mono<User> userMono) {
        return userMono.flatMap(userService::save);
    }

    // 根据ID查询
    @GetMapping("/{id}")
    public Mono<User> getById(@PathVariable Long id) {
        return userService.findById(id);
    }

    // 查询全部
    @GetMapping("/list")
    public Flux<User> list() {
        return userService.findAll();
    }

    // 用户名模糊查询
    @GetMapping("/search")
    public Flux<User> search(@RequestParam String username) {
        return userService.findByUsername(username);
    }

    // 年龄大于查询
    @GetMapping("/age")
    public Flux<User> age(@RequestParam Integer age) {
        return userService.findByAgeGreater(age);
    }

    // 更新
    @PutMapping("/{id}")
    public Mono<User> update(@PathVariable Long id, @RequestBody Mono<User> userMono) {
        return userMono.flatMap(user -> userService.update(id, user));
    }

    // 删除
    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return userService.delete(id);
    }


}
