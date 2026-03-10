import javax.swing.*;
import java.awt.*;

public class TransactionHistoryFrame extends JFrame {

    public TransactionHistoryFrame(BankAccount account) {

        String enteredPin = JOptionPane.showInputDialog("Enter PIN to View History:");

        if(!enteredPin.equals(account.getPin())){
            JOptionPane.showMessageDialog(null,"Incorrect PIN!");
            return;
        }

        setTitle("Transaction History");
        setSize(400,350);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false);

        for(String t : account.getTransactions()){
            area.append(t + "\n");
        }

        JButton backBtn = new JButton("Back");

        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);

        backBtn.addActionListener(e -> dispose());
    }
}
