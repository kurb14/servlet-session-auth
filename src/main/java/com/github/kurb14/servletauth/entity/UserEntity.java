package com.github.kurb14.servletauth.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserEntity {
    private Integer id;
    private String login;
    private String passwordHash;
}
