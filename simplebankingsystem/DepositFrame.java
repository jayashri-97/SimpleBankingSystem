import javax.swing.*;
import java.awt.*;

public class DepositFrame extends JFrame {

    public DepositFrame(BankAccount account){

        setTitle("Deposit");
        setSize(300,200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);

        JLabel label = new JLabel("Enter Amount:");
        label.setBounds(30,40,120,25);
        panel.add(label);

        JTextField amount = new JTextField();
        amount.setBounds(150,40,100,25);
        panel.add(amount);

        JButton deposit = new JButton("Deposit");
        deposit.setBounds(40,100,100,30);
        panel.add(deposit);

        JButton back = new JButton("Back");
        back.setBounds(160,100,100,30);
        panel.add(back);

        add(panel);
        setVisible(true);

        deposit.addActionListener(e->{
            try{
                double amt = Double.parseDouble(amount.getText());
                account.deposit(amt);
                JOptionPane.showMessageDialog(this,"Deposit Successful");
                dispose();
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Enter valid amount");
            }
        });

        back.addActionListener(e->dispose());
    }
}
