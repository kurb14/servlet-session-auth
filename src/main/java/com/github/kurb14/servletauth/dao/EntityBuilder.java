package com.github.kurb14.servletauth.dao;

import com.github.kurb14.servletauth.entity.UserEntity;
import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;

import java.sql.ResultSet;
import java.sql.SQLException;

@UtilityClass
public class EntityBuilder {

    @SneakyThrows
    public static UserEntity buildUserEntity(ResultSet rs) {
        UserEntity userEntity = new UserEntity();
        userEntity.setId(rs.getInt("id"));
        userEntity.setLogin(rs.getString("login"));
        userEntity.setPasswordHash(rs.getString("password_hash"));
        return userEntity;
    }
}
