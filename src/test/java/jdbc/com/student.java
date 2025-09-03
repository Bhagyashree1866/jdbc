package jdbc.com;
import java.sql.*;

public class student {
    public static void main(String[] args) {
        // Database URL and credentials
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "Bhagya@123"; // Change to your DB password

        // SQL SELECT statement
        String selectSQL = "SELECT * FROM users";

        try (
                // 1. Establish connection
                Connection conn = DriverManager.getConnection(url, user, password);

                // 2. Create Statement for SELECT
                Statement selectStmt = conn.createStatement();
        ) {
            // Fetch and display records
            ResultSet rs = selectStmt.executeQuery(selectSQL);
            System.out.println("User Records:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");

                System.out.printf("ID: %d, Name: %s, Email: %s\n", id, name, email);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
