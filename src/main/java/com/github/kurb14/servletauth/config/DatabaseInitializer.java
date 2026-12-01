package com.github.kurb14.servletauth.config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer {
    private final DataSource dataSource;

    @PostConstruct
    public void init() {
        execute("RUNSCRIPT FROM 'classpath:db/schema.sql'");
    }

    @PreDestroy
    public void shutdown() {
        execute("SHUTDOWN");
    }

    private void execute(String sql) {
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute: " + sql, e);
        }
    }
}
