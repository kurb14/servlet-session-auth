package com.github.kurb14.servletauth.validator;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

public interface ObjectValidator<T> {

    void validate(T object);

}
