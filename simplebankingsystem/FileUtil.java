import java.io.*;
import java.util.*;

public class FileUtil {
    private static final String ACCOUNT_FILE = "data/accounts.txt";
    private static final String TRANSACTION_FILE = "data/transactions.txt";

    public static void saveAccount(BankAccount account) {
        try {
            List<BankAccount> accounts = getAccounts();
            accounts.add(account);
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ACCOUNT_FILE));
            out.writeObject(accounts);
            out.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static List<BankAccount> getAccounts() {
        try {
            File f = new File(ACCOUNT_FILE);
            if (!f.exists()) return new ArrayList<>();
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(f));
            List<BankAccount> accounts = (List<BankAccount>) in.readObject();
            in.close();
            return accounts;
        } catch (Exception e) { return new ArrayList<>(); }
    }

    public static void updateAccount(BankAccount acc) {
        try {
            List<BankAccount> accounts = getAccounts();
            for (int i = 0; i < accounts.size(); i++) {
                if (accounts.get(i).getEmail().equals(acc.getEmail())) {
                    accounts.set(i, acc);
                    break;
                }
            }
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ACCOUNT_FILE));
            out.writeObject(accounts);
            out.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static BankAccount findAccountByEmail(String email) {
        for (BankAccount acc : getAccounts()) {
            if (acc.getEmail().equals(email)) return acc;
        }
        return null;
    }

    public static void saveTransaction(String email, String type, double amount) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TRANSACTION_FILE, true))) {
            bw.write(email + " : " + type + " : ₹" + amount + "\n");
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static List<String> getTransactions(String email) {
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(TRANSACTION_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(email)) list.add(line);
            }
        } catch (IOException e) {}
        return list;
    }
}
