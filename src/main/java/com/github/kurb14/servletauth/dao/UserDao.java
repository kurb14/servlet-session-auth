package com.github.kurb14.servletauth.dao;

import com.github.kurb14.servletauth.entity.UserEntity;
import lombok.SneakyThrows;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import static com.github.kurb14.servletauth.dao.EntityBuilder.*;

@Repository
public class UserDao implements Dao<Integer, UserEntity> {

    private static final String SAVE_ENTITY = """
            INSERT INTO users (login, password_hash)
            VALUES (?, ?)
            """;

    private static final String FIND_BY_LOGIN = """
            SELECT id, login, password_hash FROM users WHERE login = ?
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
            statement.setString(1, entity.getLogin());
            statement.setString(2, entity.getPasswordHash());
            statement.executeUpdate();
            ResultSet generatedKeys = statement.getGeneratedKeys();
            generatedKeys.next();
            entity.setId(generatedKeys.getInt(1));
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
            preparedStatement.setString(1, login);
            return preparedStatement.executeQuery().next();
        }
    }

    @SneakyThrows
    public Optional<UserEntity> findByLogin(String login) {
        try (var connection = dataSource.getConnection();
             var preparedStatement = connection.prepareStatement(FIND_BY_LOGIN)) {
            preparedStatement.setString(1, login);
            try (var resultSet = preparedStatement.executeQuery()) {
                return resultSet.next()
                        ? Optional.of(buildUserEntity(resultSet))
                        : Optional.empty();
            }
        }
    }

}
