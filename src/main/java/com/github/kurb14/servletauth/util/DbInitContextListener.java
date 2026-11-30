package com.github.kurb14.servletauth.util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.h2.tools.Server;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@WebListener
public class DbInitContextListener implements ServletContextListener {

    private static final String TCP_PORT = "9092";

    private Server tcpServer;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        startTcpServer();
        initSchema();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        shutdownDatabase();
        stopTcpServer();
    }

    private void startTcpServer() {
        try {
            tcpServer = Server.createTcpServer("-tcpPort", TCP_PORT).start();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to start H2 TCP server on port " + TCP_PORT, e);
        }
    }

    private void initSchema() {
        try (Connection connection = ConnectionManager.get();
             Statement statement = connection.createStatement()) {
            statement.execute("RUNSCRIPT FROM 'classpath:db/schema.sql'");
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize database schema", e);
        }
    }

    private void shutdownDatabase() {
        try (Connection connection = ConnectionManager.get();
             Statement statement = connection.createStatement()) {
            statement.execute("SHUTDOWN");
        } catch (SQLException ignored) {
        }
    }

    private void stopTcpServer() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
    }
}