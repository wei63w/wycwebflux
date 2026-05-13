package com.wyc.wycwebflux.repository;

import com.wyc.wycwebflux.entity.User;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface UserRepository extends ReactiveCrudRepository<User, Long> {

    // 根据用户名模糊查询
    Flux<User> findByUsernameContaining(String username);

    // 自定义 SQL
    @Query("SELECT * FROM t_user WHERE age > :age")
    Flux<User> findByAgeGreaterThan(Integer age);


}
