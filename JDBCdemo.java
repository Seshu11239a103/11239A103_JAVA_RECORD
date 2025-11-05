import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCDemo {
    public static void main(String[] args) {
        // Database URL, username, and password
        String url = "jdbc:mysql://localhost:3306/testdb"; // Change 'testdb' to your database name
        String user = "root"; // Your MySQL username
        String password = "password"; // Your MySQL password

        // SQL queries
        String insertQuery = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
        String selectQuery = "SELECT * FROM students";

        try (
            // 1. Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);

            // 2. Prepare insert statement
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);

            // 3. Prepare select statement
            PreparedStatement selectStmt = conn.prepareStatement(selectQuery);
        ) {
            System.out.println("✅ Connected to the database!");

            // Insert a new record
            insertStmt.setInt(1, 1);
            insertStmt.setString(2, "Alice");
            insertStmt.setInt(3, 20);
            insertStmt.executeUpdate();
            System.out.println("✅ Record inserted successfully!");

            // Retrieve and print all records
            ResultSet rs = selectStmt.executeQuery();
            System.out.println("\n📋 Student Records:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println(id + " | " + name + " | " + age);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
