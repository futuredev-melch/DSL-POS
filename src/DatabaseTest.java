
import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection conn =
                 DatabaseConnection.getConnection()) {

            System.out.println(
                "Connected to MySQL successfully!"
            );

            System.out.println(
                "Database: " + conn.getCatalog()
            );

        } catch (SQLException e) {

            System.out.println(
                "Database connection failed!"
            );

            e.printStackTrace();
        }
    }
}
