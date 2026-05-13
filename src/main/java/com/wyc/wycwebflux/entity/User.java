package com.wyc.wycwebflux.entity;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("t_user")
public class User {
    @Id
    private Long id;
    private String username;
    private Integer age;
    private String email;
}
