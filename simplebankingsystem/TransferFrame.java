import javax.swing.*;

public class TransferFrame extends JFrame {

    public TransferFrame(BankAccount account) {

        setTitle("Transfer");
        setSize(400,350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel receiverLabel = new JLabel("Receiver Name:");
        receiverLabel.setBounds(50,50,120,25);
        add(receiverLabel);

        JTextField receiverField = new JTextField();
        receiverField.setBounds(180,50,150,25);
        add(receiverField);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(50,100,120,25);
        add(amountLabel);

        JTextField amountField = new JTextField();
        amountField.setBounds(180,100,150,25);
        add(amountField);

        JButton transferBtn = new JButton("Transfer");
        transferBtn.setBounds(130,160,120,30);
        add(transferBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(130,210,120,30);
        add(backBtn);

        transferBtn.addActionListener(e -> {

            String receiverName = receiverField.getText();
            double amt = Double.parseDouble(amountField.getText());

            BankAccount receiver = BankDatabase.findAccount(receiverName);

            if(receiver == null){
                JOptionPane.showMessageDialog(this,"Receiver Not Found!");
                return;
            }

            if(amt > account.getBalance()){
                JOptionPane.showMessageDialog(this,"Insufficient Balance!");
                return;
            }

            account.setBalance(account.getBalance() - amt);
            receiver.setBalance(receiver.getBalance() + amt);

            account.addHistory("Transferred: " + amt + " to " + receiverName);
            receiver.addHistory("Received: " + amt + " from " + account.getName());

            JOptionPane.showMessageDialog(this,"Transfer Successful!");
        });

        backBtn.addActionListener(e -> {
            dispose();
            new DashboardFrame(account);
        });

        setVisible(true);
    }
}
