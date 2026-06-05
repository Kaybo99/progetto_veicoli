package com.betacom.veicoli.singleton;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class SqlConfiguration {

    private static SqlConfiguration instance;

    private Properties dbProps = new Properties();
    private Connection connection;

    // =========================
    // SINGLETON
    // =========================
    private SqlConfiguration() {
        loadConfig();
    }

    public static SqlConfiguration getInstance() {
        if (instance == null) {
            instance = new SqlConfiguration();
        }
        return instance;
    }

    // =========================
    // LOAD CONFIG
    // =========================
    private void loadConfig() {
        try (InputStream input = new FileInputStream("src/db.properties")) {
            dbProps.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Errore caricamento db.properties", e);
        }
    }

    // =========================
    // CONNECTION
    // =========================
    public Connection getConnection() throws SQLException {

        if (connection == null || connection.isClosed()) {

            connection = DriverManager.getConnection(
                    dbProps.getProperty("db.url"),
                    dbProps.getProperty("db.user"),
                    dbProps.getProperty("db.password")
            );
        }

        return connection;
    }

    // =========================
    // CLOSE CONNECTION
    // =========================
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Errore chiusura connessione", e);
        }
    }

    // =========================
    // GETTERS CONFIG
    // =========================
    public String getUrl() {
        return dbProps.getProperty("db.url");
    }

    public String getUser() {
        return dbProps.getProperty("db.user");
    }

    public String getPassword() {
        return dbProps.getProperty("db.password");

    }
}