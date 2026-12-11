
import java.sql.*;

public class JDBCSelect {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(
                    url, user, password);

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM student");

            System.out.println("ID  NAME  MARK");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "  " +
                    rs.getString("name") + "  " +
                    rs.getInt("mark"));
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
