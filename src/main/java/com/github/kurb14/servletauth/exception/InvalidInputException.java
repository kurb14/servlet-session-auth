package com.github.kurb14.servletauth.exception;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class InvalidInputException extends RuntimeException {

    private final Map<String, List<String>> errors;

    public InvalidInputException(Map<String, List<String>> errors) {
        super("Invalid input: " + errors);
        this.errors = errors;
    }

    public InvalidInputException(String field, String message) {
        this(Map.of(field, List.of(message)));
    }

}
