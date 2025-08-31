import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnectDemo {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/jdbc_demo";
        String user = "postgres";
        String password = "postgres";

        // Try-with-resources ensures connection closes automatically
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            if (connection != null) {
                System.out.println("Connected to PostgreSQL successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Connection failed:");
            e.printStackTrace();
        }
    }
}
