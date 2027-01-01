
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "your_password";

        String sql = "SELECT * FROM Student";

        try (Connection con =
                DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            ResultSetMetaData md = rs.getMetaData();

            int count = md.getColumnCount();

            System.out.println("Total Columns: " + count);

            for (int i = 1; i <= count; i++) {
                System.out.println(
                    "Column " + i + ": " +
                    md.getColumnName(i)
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
