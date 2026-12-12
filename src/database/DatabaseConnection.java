
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:mysql://127.0.0.1:3306/retail_pos_db";

    private static final String USER = "root";

    private static String getPassword() throws SQLException {

        Properties properties = new Properties();

        try (FileInputStream file =
                 new FileInputStream(".env")) {

            properties.load(file);

            return properties.getProperty(
                "MYSQL_ROOT_PASSWORD"
            );

        } catch (IOException e) {

            throw new SQLException(
                "Unable to read database credentials.", e
            );
        }
    }

    public static Connection getConnection()
            throws SQLException {

        String password = getPassword();

        if (password == null || password.isBlank()) {
            throw new SQLException(
                "Database password is missing."
            );
        }

        return DriverManager.getConnection(
            URL, USER, password
        );
    }
}
