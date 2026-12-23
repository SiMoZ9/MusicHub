package org.musichub.com.utils;

import org.musichub.com.eccezioni.DBNonRaggiungibile;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static Connection connection;

    private DBConnection() {
    }

    public static synchronized Connection getConnection() throws DBNonRaggiungibile {
        try {
            if (connection == null || connection.isClosed()) {
                try (InputStream input = new FileInputStream("src/main/jdbc/db.properties")) {
                    Properties properties = new Properties();
                    properties.load(input);

                    String url = properties.getProperty("CONNECTION_URL");
                    String user = properties.getProperty("LOGIN_USER");
                    String pass = properties.getProperty("LOGIN_PASS");

                    connection = DriverManager.getConnection(url, user, pass);
                }
            }
            return connection;
        } catch (IOException | SQLException e) {
            throw new DBNonRaggiungibile("Database non raggiungibile", e);
        }
    }

    public static synchronized void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
            }
        } catch (SQLException e) {
        }
    }
}
