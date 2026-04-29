import javax.swing.*;
import java.awt.*;

public class ATMGUI {

    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private double balance = 1000;
    private final int PIN = 1234;

    public ATMGUI() {
        frame = new JFrame("ATM Machine");
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "Login");
        mainPanel.add(createMenuPanel(), "Menu");
        mainPanel.add(createDepositPanel(), "Deposit");
        mainPanel.add(createWithdrawPanel(), "Withdraw");
        mainPanel.add(createBalancePanel(), "Balance");

        frame.add(mainPanel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // LOGIN (UPDATED)
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Enter PIN:");

        // CHANGED: hides input with asterisks
        JPasswordField pinField = new JPasswordField(10);

        JButton loginBtn = new JButton("Login");

        loginBtn.addActionListener(e -> {
            try {
                String pinText = new String(pinField.getPassword());
                int enteredPin = Integer.parseInt(pinText);

                if (enteredPin == PIN) {
                    pinField.setText(""); // clear after success
                    cardLayout.show(mainPanel, "Menu");
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid PIN");
                    pinField.setText(""); // clear after wrong PIN
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter numbers only");
                pinField.setText(""); // clear on error
            }
        });

        panel.add(label);
        panel.add(pinField);
        panel.add(loginBtn);
        return panel;
    }

    // MENU
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1));

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton balanceBtn = new JButton("Check Balance");
        JButton logoutBtn = new JButton("Logout");
        JButton exitBtn = new JButton("Exit");

        depositBtn.addActionListener(e -> cardLayout.show(mainPanel, "Deposit"));
        withdrawBtn.addActionListener(e -> cardLayout.show(mainPanel, "Withdraw"));
        balanceBtn.addActionListener(e -> {
            updateBalanceLabel();
            cardLayout.show(mainPanel, "Balance");
        });

        logoutBtn.addActionListener(e -> cardLayout.show(mainPanel, "Login"));
        exitBtn.addActionListener(e -> System.exit(0));

        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(balanceBtn);
        panel.add(logoutBtn);
        panel.add(exitBtn);

        return panel;
    }

    // DEPOSIT
    private JPanel createDepositPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

        JLabel label = new JLabel("Enter deposit amount:");
        JTextField amountField = new JTextField();
        JButton submitBtn = new JButton("Submit");
        JButton backBtn = new JButton("Back");

        submitBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount > 0) {
                    balance += amount;
                    JOptionPane.showMessageDialog(frame, "Deposited $" + amount);
                    amountField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "Enter positive amount");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input");
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(label);
        panel.add(amountField);
        panel.add(submitBtn);
        panel.add(backBtn);

        return panel;
    }

    // WITHDRAW
    private JPanel createWithdrawPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

        JLabel label = new JLabel("Enter withdraw amount:");
        JTextField amountField = new JTextField();
        JButton submitBtn = new JButton("Submit");
        JButton backBtn = new JButton("Back");

        submitBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    JOptionPane.showMessageDialog(frame, "Withdrawn $" + amount);
                    amountField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid or insufficient funds");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input");
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(label);
        panel.add(amountField);
        panel.add(submitBtn);
        panel.add(backBtn);

        return panel;
    }

    // BALANCE
    private JLabel balanceLabel;

    private JPanel createBalancePanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1));

        balanceLabel = new JLabel("", SwingConstants.CENTER);
        JButton backBtn = new JButton("Back");

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(new JLabel("Your Balance:", SwingConstants.CENTER));
        panel.add(balanceLabel);
        panel.add(backBtn);

        return panel;
    }

    private void updateBalanceLabel() {
        balanceLabel.setText("$" + balance);
    }

    public static void main(String[] args) {
        new ATMGUI();
    }
}