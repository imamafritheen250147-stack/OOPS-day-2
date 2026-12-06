package mini_project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.*;

public class PaymentGatewaySimulator extends JFrame {

    JTextField merchantField, customerField, amountField, idField;
    JTextArea output;

    HashMap<String, Transaction> transactions = new HashMap<>();
    ArrayList<Transaction> history = new ArrayList<>();
    Queue<Transaction> pendingQueue = new LinkedList<>();

    Random random = new Random();

    // MySQL connection details
    String url = "jdbc:mysql://localhost:3306/payment_simulator";
    String user = "root";
    String password = "YOUR_MYSQL_PASSWORD";

    PaymentGatewaySimulator() {

        setTitle("PAYMENT GATEWAY SIMULATOR");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "PAYMENT GATEWAY SIMULATOR",
                JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 22));

        panel.add(title, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        merchantField = new JTextField();
        customerField = new JTextField();
        amountField = new JTextField();
        idField = new JTextField();

        inputPanel.add(new JLabel("Merchant Name:"));
        inputPanel.add(merchantField);

        inputPanel.add(new JLabel("Customer Name:"));
        inputPanel.add(customerField);

        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);

        inputPanel.add(new JLabel("Transaction ID:"));
        inputPanel.add(idField);

        JButton paymentButton = new JButton("Simulate Payment");
        JButton searchButton = new JButton("Search Transaction");
        JButton viewButton = new JButton("View All");
        JButton refundButton = new JButton("Refund");
        JButton reportButton = new JButton("Report");

        inputPanel.add(paymentButton);
        inputPanel.add(searchButton);
        inputPanel.add(viewButton);
        inputPanel.add(refundButton);
        inputPanel.add(reportButton);

        panel.add(inputPanel, BorderLayout.CENTER);

        output = new JTextArea(12, 40);
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(output);

        panel.add(scroll, BorderLayout.SOUTH);

        add(panel);

        paymentButton.addActionListener(e -> simulatePayment());
        searchButton.addActionListener(e -> searchTransaction());
        viewButton.addActionListener(e -> viewAll());
        refundButton.addActionListener(e -> refund());
        reportButton.addActionListener(e -> report());

        setVisible(true);
    }

    // Generate unique transaction ID
    String generateID() {

        return "TXN" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12);
    }

    // Database connection
    Connection getConnection() throws SQLException {

        return DriverManager.getConnection(url, user, password);
    }

    // Save transaction in MySQL
    void saveTransaction(Transaction t) {

        String sql = "INSERT INTO transactions "
                + "(transaction_id, merchant, customer, amount, "
                + "status, refund_status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.id);
            ps.setString(2, t.merchant);
            ps.setString(3, t.customer);
            ps.setDouble(4, t.amount);
            ps.setString(5, t.status);
            ps.setString(6, t.refundStatus);

            ps.executeUpdate();

            output.append("\nDatabase saved successfully!");

        } catch (SQLException ex) {

            output.append("\nDatabase Error: " + ex.getMessage());
        }
    }

    // Simulate payment
    void simulatePayment() {

        try {

            String merchant = merchantField.getText().trim();
            String customer = customerField.getText().trim();
            double amount = Double.parseDouble(
                    amountField.getText().trim());

            if (merchant.isEmpty() || customer.isEmpty()
                    || amount <= 0) {

                JOptionPane.showMessageDialog(
                        this, "Enter valid payment details!");
                return;
            }

            String id = generateID();

            Transaction t = new Transaction(
                    id, merchant, customer, amount,
                    random.nextInt(100) < 80 ? "SUCCESS" : "FAILED");

            pendingQueue.add(t);
            pendingQueue.poll();

            transactions.put(id, t);
            history.add(t);

            output.append("\n-----------------------------");
            output.append("\nPAYMENT RESULT");
            output.append("\nTransaction ID: " + t.id);
            output.append("\nMerchant: " + t.merchant);
            output.append("\nCustomer: " + t.customer);
            output.append("\nAmount: Rs." + t.amount);
            output.append("\nStatus: " + t.status);
            output.append("\nRefund Status: " + t.refundStatus);

            saveTransaction(t);

            idField.setText("");
            merchantField.setText("");
            customerField.setText("");
            amountField.setText("");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid amount!");
        }
    }

    // Search transaction
    void searchTransaction() {

        String id = idField.getText().trim();

        Transaction t = transactions.get(id);

        if (t == null) {

            output.append("\nTransaction not found!");

        } else {

            output.append("\n" + t);
        }
    }

    // View all transactions
    void viewAll() {

        output.append("\n\nALL TRANSACTIONS");

        if (history.isEmpty()) {
            output.append("\nNo transactions available.");
            return;
        }

        for (Transaction t : history) {
            output.append("\n" + t);
            output.append("\n-----------------------------");
        }
    }

    // Refund transaction
    void refund() {

        String id = idField.getText().trim();

        Transaction t = transactions.get(id);

        if (t == null) {

            output.append("\nTransaction not found!");

        } else if (!t.status.equals("SUCCESS")) {

            output.append("\nRefund not possible for failed payment!");

        } else if (t.refundStatus.equals("REFUNDED")) {

            output.append("\nAlready refunded!");

        } else {

            t.refundStatus = "REFUNDED";

            String sql = "UPDATE transactions SET refund_status=? "
                    + "WHERE transaction_id=?";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, "REFUNDED");
                ps.setString(2, id);

                ps.executeUpdate();

                output.append("\nRefund successful!");
                output.append("\nRefund Amount: Rs." + t.amount);

            } catch (SQLException ex) {

                t.refundStatus = "NOT_REFUNDED";

                output.append("\nRefund database error: "
                        + ex.getMessage());
            }
        }
    }

    // Payment report
    void report() {

        int success = 0;
        int failed = 0;
        int refunded = 0;

        double totalAmount = 0;

        for (Transaction t : history) {

            totalAmount += t.amount;

            if (t.status.equals("SUCCESS")) {
                success++;
            }

            if (t.status.equals("FAILED")) {
                failed++;
            }

            if (t.refundStatus.equals("REFUNDED")) {
                refunded++;
            }
        }

        output.append("\n\nPAYMENT REPORT");
        output.append("\nTotal Transactions: " + history.size());
        output.append("\nSuccessful Payments: " + success);
        output.append("\nFailed Payments: " + failed);
        output.append("\nRefunded Transactions: " + refunded);
        output.append("\nTotal Amount: Rs." + totalAmount);
        output.append("\nHashMap Entries: " + transactions.size());
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new PaymentGatewaySimulator());
    }

    // Transaction class
    class Transaction {

        String id;
        String merchant;
        String customer;
        double amount;
        String status;
        String refundStatus;

        Transaction(String id, String merchant,
                String customer, double amount, String status) {

            this.id = id;
            this.merchant = merchant;
            this.customer = customer;
            this.amount = amount;
            this.status = status;
            this.refundStatus = "NOT_REFUNDED";
        }

        public String toString() {

            return "\nTransaction ID: " + id
                    + "\nMerchant: " + merchant
                    + "\nCustomer: " + customer
                    + "\nAmount: Rs." + amount
                    + "\nStatus: " + status
                    + "\nRefund Status: " + refundStatus;
        }
    }
}
