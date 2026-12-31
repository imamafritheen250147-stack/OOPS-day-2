
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Details");

        String[] columns = {
            "ID", "Name", "Department"
        };

        String[][] data = {
            {"101", "Arun", "CSE"},
            {"102", "Bala", "ECE"},
            {"103", "Kumar", "IT"}
        };

        JTable table = new JTable(data, columns);

        JScrollPane sp = new JScrollPane(table);

        frame.add(sp);
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        frame.setVisible(true);
    }
}
