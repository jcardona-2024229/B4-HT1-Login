package org.jonatancardona.system.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL =
            "jdbc:mysql://" + Environment.LOCATION_SERVICE
            + "/" + Environment.DATA_BASE
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private ConexionDB() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                URL,
                Environment.USER,
                Environment.PASSWORD
        );
    }
}