package com.wyc.wycwebflux.service;

import com.wyc.wycwebflux.entity.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {
    Mono<User> save(User user);
    Mono<User> findById(Long id);
    Flux<User> findAll();
    Flux<User> findByUsername(String username);
    Flux<User> findByAgeGreater(Integer age);
    Mono<User> update(Long id, User user);
    Mono<Void> delete(Long id);
}
