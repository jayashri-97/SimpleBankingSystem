import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Login");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);

        JLabel title = new JLabel("Login");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(160,20,100,30);
        panel.add(title);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50,80,100,25);
        panel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150,80,150,25);
        panel.add(nameField);

        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setBounds(50,120,100,25);
        panel.add(pinLabel);

        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(150,120,150,25);
        panel.add(pinField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(140,180,100,30);
        panel.add(loginBtn);

        add(panel);
        setVisible(true);

        loginBtn.addActionListener(e -> {

            String name = nameField.getText();
            String pin = new String(pinField.getPassword());

            for(BankAccount acc : CreateAccountFrame.accounts){
                if(acc.getName().equals(name) && acc.getPin().equals(pin)){
                    JOptionPane.showMessageDialog(this,"Login Successful");
                    dispose();
                    new DashboardFrame(acc);
                    return;
                }
            }

            JOptionPane.showMessageDialog(this,"Invalid Credentials");
        });
    }
}
