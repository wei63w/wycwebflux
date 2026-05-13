package com.wyc.wycwebflux.service.impl;

import com.wyc.wycwebflux.entity.User;
import com.wyc.wycwebflux.repository.UserRepository;
import com.wyc.wycwebflux.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public Mono<User> save(User user) {
        return userRepository.save(user);
    }

    @Override
    public Mono<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Flux<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Flux<User> findByUsername(String username) {
        return userRepository.findByUsernameContaining(username);
    }

    @Override
    public Flux<User> findByAgeGreater(Integer age) {
        return userRepository.findByAgeGreaterThan(age);
    }

    @Override
    public Mono<User> update(Long id, User user) {
        return userRepository.findById(id)
                .flatMap(exist -> {
                    exist.setUsername(user.getUsername());
                    exist.setAge(user.getAge());
                    exist.setEmail(user.getEmail());
                    return userRepository.save(exist);
                });
    }

    @Override
    public Mono<Void> delete(Long id) {
        return userRepository.deleteById(id);
    }
}
