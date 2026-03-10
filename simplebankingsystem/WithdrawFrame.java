import javax.swing.*;
import java.awt.*;

public class WithdrawFrame extends JFrame {

    public WithdrawFrame(BankAccount account) {

        setTitle("Withdraw Money");
        setSize(350,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel label = new JLabel("Enter Amount:");
        label.setBounds(30,40,120,25);
        panel.add(label);

        JTextField amountField = new JTextField();
        amountField.setBounds(150,40,120,25);
        panel.add(amountField);

        JButton withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(50,120,100,30);
        panel.add(withdrawBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(170,120,100,30);
        panel.add(backBtn);

        add(panel);
        setVisible(true);

        withdrawBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Enter valid amount!");
                }
                else if (amount > account.getBalance()) {
                    JOptionPane.showMessageDialog(this, "Insufficient Balance!");
                }
                else {
                    account.withdraw(amount);
                    JOptionPane.showMessageDialog(this, "Withdraw Successful!");
                    dispose();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter numeric value!");
            }
        });

        backBtn.addActionListener(e -> dispose());
    }
}
