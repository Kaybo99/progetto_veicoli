package com.betacom.veicoli.singleton;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    public static Connection getConnection() throws Exception {

        SqlConfiguration cfg = SqlConfiguration.getInstance();

        return DriverManager.getConnection(
                cfg.getUrl(),
                cfg.getUser(),
                cfg.getPassword()
        );
    }
}