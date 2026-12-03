package com.github.kurb14.servletauth.validator;

public interface ObjectValidator<T> {

    void validate(T object);

}
