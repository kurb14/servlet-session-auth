package com.github.kurb14.servletauth.service;

import com.github.kurb14.servletauth.dao.UserDao;
import com.github.kurb14.servletauth.dto.CreateUserDto;
import com.github.kurb14.servletauth.dto.ReadUserDto;
import com.github.kurb14.servletauth.entity.UserEntity;
import com.github.kurb14.servletauth.exception.InvalidInputException;
import com.github.kurb14.servletauth.jbcrypt.JbcryptUtil;
import com.github.kurb14.servletauth.validator.ObjectValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserDao userDao;
    private final ObjectValidator<CreateUserDto> validator;

    public ReadUserDto register(CreateUserDto user) {
        validator.validate(user);
        if (userDao.existsByLogin(user.getLogin())) throw new InvalidInputException("login", "This user already exists, login is already taken");
        UserEntity userEntity = new UserEntity();
        userEntity.setLogin(user.getLogin());
        userEntity.setPasswordHash(JbcryptUtil.calculatePasswordHash(user.getPassword()));
        userDao.save(userEntity);
        return ReadUserDto.builder().id(userEntity.getId()).login(userEntity.getLogin()).build();
    }
}
