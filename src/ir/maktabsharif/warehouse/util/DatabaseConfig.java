package ir.maktabsharif.warehouse.util;

import ir.maktabsharif.warehouse.exception.DatabaseConnectionException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class DatabaseConfig {
    private static final String URL = "jdbc:postgresql://localhost:5432/hw18";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "2117";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }
        catch (SQLException e) {
            throw new DatabaseConnectionException("Connection to Database Failed!" + e.getMessage());
        }
    }
}
