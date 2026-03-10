import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CreateAccountFrame extends JFrame {

    public static ArrayList<BankAccount> accounts = new ArrayList<>();

    public CreateAccountFrame() {

        setTitle("Create Account");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);

        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(120,20,200,30);
        panel.add(title);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50,80,100,25);
        panel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150,80,150,25);
        panel.add(nameField);

        JLabel pinLabel = new JLabel("Set PIN:");
        pinLabel.setBounds(50,120,100,25);
        panel.add(pinLabel);

        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(150,120,150,25);
        panel.add(pinField);

        JButton createBtn = new JButton("Create Account");
        createBtn.setBounds(120,180,150,30);
        panel.add(createBtn);

        add(panel);
        setVisible(true);

        createBtn.addActionListener(e -> {

            String name = nameField.getText();
            String pin = new String(pinField.getPassword());

            if(name.isEmpty() || pin.isEmpty()){
                JOptionPane.showMessageDialog(this,"Fill all fields!");
                return;
            }

            for(BankAccount acc : accounts){
                if(acc.getName().equals(name) && acc.getPin().equals(pin)){
                    JOptionPane.showMessageDialog(this,"Account already exists!");
                    return;
                }
            }

            BankAccount newAcc = new BankAccount(name,pin,0);
            accounts.add(newAcc);

            JOptionPane.showMessageDialog(this,"Account Created Successfully!");
            dispose();
            new LoginFrame();
        });
    }
}
