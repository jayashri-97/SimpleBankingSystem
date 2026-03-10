import javax.swing.*;
import java.awt.*;

public class ChangePinFrame extends JFrame {

    public ChangePinFrame(BankAccount account) {

        setTitle("Change PIN");
        setSize(350,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel oldPinLabel = new JLabel("Enter Old PIN:");
        oldPinLabel.setBounds(30,40,120,25);
        panel.add(oldPinLabel);

        JPasswordField oldPinField = new JPasswordField();
        oldPinField.setBounds(150,40,120,25);
        panel.add(oldPinField);

        JLabel newPinLabel = new JLabel("Enter New PIN:");
        newPinLabel.setBounds(30,90,120,25);
        panel.add(newPinLabel);

        JPasswordField newPinField = new JPasswordField();
        newPinField.setBounds(150,90,120,25);
        panel.add(newPinField);

        JButton changeBtn = new JButton("Change PIN");
        changeBtn.setBounds(50,170,120,30);
        panel.add(changeBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(180,170,100,30);
        panel.add(backBtn);

        add(panel);
        setVisible(true);

        changeBtn.addActionListener(e -> {

            String oldPin = new String(oldPinField.getPassword());
            String newPin = new String(newPinField.getPassword());

            if (oldPin.isEmpty() || newPin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
            }
            else if (!oldPin.equals(account.getPin())) {
                JOptionPane.showMessageDialog(this, "Incorrect Old PIN!");
            }
            else {
                account.changePin(newPin);
                JOptionPane.showMessageDialog(this, "PIN Changed Successfully!");
                dispose();
            }
        });

        backBtn.addActionListener(e -> dispose());
    }
}
