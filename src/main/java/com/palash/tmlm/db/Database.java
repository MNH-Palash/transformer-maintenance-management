package com.palash.tmlm.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Database {
    private Database() {}

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault(
                "TMLM_DB_URL", "jdbc:mysql://localhost:3306/transformer_maintenance");
        String user = System.getenv().getOrDefault("TMLM_DB_USER", "root");
        String password = System.getenv().getOrDefault("TMLM_DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }
}
