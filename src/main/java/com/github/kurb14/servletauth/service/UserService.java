package com.github.kurb14.servletauth.service;

import com.github.kurb14.servletauth.dao.UserDao;
import com.github.kurb14.servletauth.dto.CreateUserDto;
import com.github.kurb14.servletauth.dto.ReadUserDto;
import com.github.kurb14.servletauth.entity.UserEntity;
import com.github.kurb14.servletauth.exception.InvalidInputException;
import com.github.kurb14.servletauth.jbcrypt.JbcryptUtil;
import com.github.kurb14.servletauth.mapper.UserMapper;
import com.github.kurb14.servletauth.validator.ObjectValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserDao userDao;
    private final ObjectValidator<CreateUserDto> validator;
    private final UserMapper userMapper;

    public ReadUserDto register(CreateUserDto user) {
        validator.validate(user);
        if (userDao.existsByLogin(user.getLogin())) throw new InvalidInputException("login", "This user already exists, login is already taken");
        UserEntity userEntity = userMapper.toEntity(user);
        userEntity.setPasswordHash(JbcryptUtil.calculatePasswordHash(user.getPassword()));
        userDao.save(userEntity);
        return ReadUserDto.builder().id(userEntity.getId()).login(userEntity.getLogin()).build();
    }

    public ReadUserDto login(String login, String password) {
        if (login == null || login.isBlank()) throw new InvalidInputException("login", "Invalid login input");
        else if (password == null || password.isBlank()) throw new InvalidInputException("password", "Invalid password input");
        return userDao.findByLogin(login)
                .filter(entity -> JbcryptUtil.checkPassword(password, entity.getPasswordHash()))
                .map(userMapper::toReadUserDto)
                .orElseThrow(() -> new InvalidInputException("login", "Invalid login input"));
    }
}
