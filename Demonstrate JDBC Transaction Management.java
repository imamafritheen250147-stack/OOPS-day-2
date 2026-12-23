
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bank";
        String user = "root";
        String password = "your_password";

        try {
            Connection con =
                DriverManager.getConnection(url, user, password);

            con.setAutoCommit(false);

            String debit =
                "UPDATE accounts SET balance = balance - 500 "
                + "WHERE id = 1";

            String credit =
                "UPDATE accounts SET balance = balance + 500 "
                + "WHERE id = 2";

            try (Statement st = con.createStatement()) {
                int a = st.executeUpdate(debit);
                int b = st.executeUpdate(credit);

                if (a == 1 && b == 1) {
                    con.commit();
                    System.out.println("Transaction Successful");
                } else {
                    con.rollback();
                    System.out.println("Transaction Rolled Back");
                }
            }

            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
