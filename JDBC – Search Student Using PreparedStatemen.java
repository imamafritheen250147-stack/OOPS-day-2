
import java.sql.*;
import java.util.*;

public class JDBCSearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(
                    url, user, password);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String query =
                    "SELECT * FROM student WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Name: " +
                        rs.getString("name"));

                System.out.println("Mark: " +
                        rs.getInt("mark"));
            } else {
                System.out.println("Student Not Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
