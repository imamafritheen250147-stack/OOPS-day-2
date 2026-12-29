
import javax.swing.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Button Example");

        JButton button = new JButton("Click Me");

        JLabel label = new JLabel("Welcome");

        button.setBounds(100, 50, 120, 30);
        label.setBounds(100, 100, 200, 30);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Button Clicked!");
            }
        });

        frame.add(button);
        frame.add(label);

        frame.setSize(350, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        frame.setVisible(true);
    }
}
