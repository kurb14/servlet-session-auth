package com.github.kurb14.servletauth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class CreateUserDto {

    @NotBlank(message = "Login cannot be empty.")
    @Size(min = 6, max = 64, message = "Login cannot be shorter than 6 or longer than 64 characters.")
    @Pattern(regexp = "[a-zA-Z0-9_]+", message = "Only latin characters, digits, and underscores are permitted.")
    String login;

    @NotBlank(message = "Password cannot be empty.")
    @Size(min = 8, max = 72, message = "Password cannot be shorter than 8 or longer than 72 characters.")
    @Pattern(regexp = "\\p{Graph}+", message = "Use only Latin letters, digits and symbols (no spaces)")
    String password;
}
