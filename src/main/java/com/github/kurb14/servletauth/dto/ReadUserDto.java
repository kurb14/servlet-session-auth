package com.github.kurb14.servletauth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class ReadUserDto {
    Integer id;
    String login;
}


