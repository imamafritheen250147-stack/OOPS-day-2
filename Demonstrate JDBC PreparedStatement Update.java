
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "your_password";

        String sql =
            "UPDATE Student SET name = ? WHERE id = ?";

        try (Connection con =
                DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Imam");
            ps.setInt(2, 101);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Record Updated Successfully");
            } else {
                System.out.println("Student Not Found");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
