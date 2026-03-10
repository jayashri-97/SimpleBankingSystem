import java.util.ArrayList;

public class BankAccount {

    private String name;
    private String pin;
    private double balance;
    private ArrayList<String> transactions;

    public BankAccount(String name, String pin, double balance) {
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        transactions = new ArrayList<>();
        transactions.add("Account Created with Balance ₹" + balance);
    }

    public String getName() { return name; }

    public String getPin() { return pin; }

    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited ₹" + amount);
    }

    public void withdraw(double amount) {
        balance -= amount;
        transactions.add("Withdraw ₹" + amount);
    }

    public void changePin(String newPin) {
        this.pin = newPin;
        transactions.add("PIN Changed Successfully");
    }

    public ArrayList<String> getTransactions() {
        return transactions;
    }
}
