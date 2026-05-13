package com.wyc.wycwebflux.config;

import com.wyc.wycwebflux.handler.UserHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class UserRouter {
    @Bean
    public RouterFunction<ServerResponse> userRoute(UserHandler userHandler) {
        return route()
                .POST("/user", userHandler::create)
                .GET("/user/{id}", userHandler::getById)
                .GET("/user/list", userHandler::list)
                .GET("/user/search", userHandler::search)
                .PUT("/user/{id}", userHandler::update)
                .DELETE("/user/{id}", userHandler::delete)
                .build();
    }


}
