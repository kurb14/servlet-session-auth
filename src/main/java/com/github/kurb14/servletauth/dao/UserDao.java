package com.github.kurb14.servletauth.dao;

import com.github.kurb14.servletauth.entity.UserEntity;
import lombok.SneakyThrows;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class UserDao implements Dao<Integer, UserEntity> {

    private static final String SAVE_ENTITY = """
            INSERT INTO users (login, password_hash)
            VALUES (?, ?)
            """;

    private static final String FIND_BY_LOGIN = """
            SELECT login FROM users WHERE login = ?;
    """;

    private final DataSource dataSource;

    public UserDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Optional<UserEntity> findById(Integer id) {
        return null;
    }

    @Override
    public List<UserEntity> findAll() {
        return List.of();
    }

    @SneakyThrows
    @Override
    public UserEntity save(UserEntity entity) {
        try (var connection = dataSource.getConnection();
            var statement = connection.prepareStatement(SAVE_ENTITY, Statement.RETURN_GENERATED_KEYS)) {
            connection.setAutoCommit(false);
            statement.setString(1, entity.getLogin());
            statement.setString(2, entity.getPasswordHash());
            statement.executeUpdate();
            ResultSet generatedKeys = statement.getGeneratedKeys();
            generatedKeys.next();
            entity.setId(generatedKeys.getInt(1));
            connection.commit();
        }
        return entity;
    }

    @Override
    public boolean delete(UserEntity entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer id) {
        return false;
    }

    @SneakyThrows
    public boolean existsByLogin(String login) {
        try (var connection = dataSource.getConnection(); var preparedStatement = connection.prepareStatement(FIND_BY_LOGIN)) {
            connection.setAutoCommit(false);
            preparedStatement.setString(1, login);
            boolean isExist = preparedStatement.executeQuery().next();
            connection.commit();
            return isExist;

        }
    }

}
