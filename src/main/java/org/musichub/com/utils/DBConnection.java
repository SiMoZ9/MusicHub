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

    public static void init() throws SQLException, IOException, DBNonRaggiungibile {
        try (InputStream dbProp = new FileInputStream("src/main/jdbc/db.properties")) {
            Properties props = new Properties();

            props.load(dbProp);

            connection = DriverManager.getConnection(
                    props.getProperty("URL"),
                    props.getProperty("LOGIN_USER"),
                    props.getProperty("LOGIN_PASS")
            );

        } catch (IOException | SQLException e) {
            throw new DBNonRaggiungibile("DB non raggiungibile", e);
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
