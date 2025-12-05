package org.daodao.jdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.daodao.jdbc.config.PostgresConfig;
import org.daodao.jdbc.connectors.PostgresConnector;
import org.daodao.jdbc.exceptions.PropertyException;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PostgresClientMain {
    
    private static final Logger log = LoggerFactory.getLogger(PostgresClientMain.class);

    public static void main(String[] args) {
        new PostgresClientMain().run();
    }

    private void run() {
        try {
            actionOnPostgres();
        } catch (Exception e) {
            log.error("Application error: ", e);
        }
    }
    

    
    private void actionOnPostgres() {
        PostgresConnector postgresConnector = null;
        try {
            // Load configuration from application.properties
            PostgresConfig config = new PostgresConfig();
            
            // Create PostgreSQL connector using configuration
            postgresConnector = new PostgresConnector(
                    config.getPostgresHost(),
                    config.getPostgresPort(),
                    config.getPostgresDatabase(),
                    config.getPostgresUsername(),
                    config.getPostgresPassword()
            );

            postgresConnector.connect();
            log.info("Successfully connected to PostgreSQL database.");
            
            // Execute query from configuration
            try (ResultSet resultSet = postgresConnector.read(config.getPostgresSql())) {
                int count = 0;
                while (resultSet.next() && count < 2) {
                    log.info("User ID: {}, Name: {}", resultSet.getInt("user_id"), resultSet.getString("username"));
                    count++;
                }
            }

        } catch (SQLException e) {
            log.error("Database error occurred: ", e);
        } catch (PropertyException e) {
            log.error("Configuration error occurred: ", e);
        } catch (Exception e) {
            log.error("Unexpected error occurred: ", e);
        } finally {
            if (postgresConnector != null) postgresConnector.disconnect();
        }
    }

}