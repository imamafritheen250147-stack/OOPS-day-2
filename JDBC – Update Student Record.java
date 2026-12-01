
import java.sql.*;

public class JDBCUpdate {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(
                    url, user, password);

            String query = "UPDATE student SET mark=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 95);
            ps.setInt(2, 101);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Record Updated Successfully");
            else
                System.out.println("Student Not Found");

            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
