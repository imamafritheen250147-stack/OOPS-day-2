
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "your_password";

        String sql =
            "INSERT INTO Student(id, name) VALUES (?, ?)";

        try (Connection con =
                DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 201);
            ps.setString(2, "Arun");
            ps.addBatch();

            ps.setInt(1, 202);
            ps.setString(2, "Bala");
            ps.addBatch();

            int[] result = ps.executeBatch();

            System.out.println(
                "Records Inserted: " + result.length
            );

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
