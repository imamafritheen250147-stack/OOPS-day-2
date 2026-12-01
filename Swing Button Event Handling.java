
import javax.swing.*;
import java.awt.event.*;

public class ButtonEventDemo {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Event Handling");

        JButton button = new JButton("Submit");

        JLabel label = new JLabel("Click Submit");

        button.setBounds(100, 50, 100, 30);
        label.setBounds(80, 100, 200, 30);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Registration Successful!");
            }
        });

        frame.add(button);
        frame.add(label);

        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
