
import java.sql.*;

public class JDBCDelete {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(
                    url, user, password);

            String query = "DELETE FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Record Deleted Successfully");
            else
                System.out.println("Student Not Found");

            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
