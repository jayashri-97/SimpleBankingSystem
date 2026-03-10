import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private BankAccount account;
    private JLabel balanceLabel;

    public DashboardFrame(BankAccount account) {

        this.account = account;

        setTitle("Dashboard");
        setSize(500,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel welcome = new JLabel("Welcome, " + account.getName(),SwingConstants.CENTER);
        welcome.setFont(new Font("Arial",Font.BOLD,20));

        balanceLabel = new JLabel("Balance: ₹ " + account.getBalance(),SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Arial",Font.PLAIN,18));

        JPanel top = new JPanel(new GridLayout(2,1));
        top.add(welcome);
        top.add(balanceLabel);

        JPanel buttons = new JPanel(new GridLayout(6,1,10,10));
        buttons.setBorder(BorderFactory.createEmptyBorder(30,120,30,120));

        JButton deposit = new JButton("Deposit");
        JButton withdraw = new JButton("Withdraw");
        JButton changePin = new JButton("Change PIN");
        JButton history = new JButton("Transaction History");
        JButton logout = new JButton("Logout");

        buttons.add(deposit);
        buttons.add(withdraw);
        buttons.add(changePin);
        buttons.add(history);
        buttons.add(logout);

        mainPanel.add(top,BorderLayout.NORTH);
        mainPanel.add(buttons,BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);

        deposit.addActionListener(e -> {
            new DepositFrame(account);
            refresh();
        });

        withdraw.addActionListener(e -> {
            new WithdrawFrame(account);
            refresh();
        });

        changePin.addActionListener(e -> new ChangePinFrame(account));

        history.addActionListener(e -> new TransactionHistoryFrame(account));

        logout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });
    }

    private void refresh(){
        balanceLabel.setText("Balance: ₹ " + account.getBalance());
    }
}
