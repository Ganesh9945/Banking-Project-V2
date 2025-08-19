import java.io.*;
import java.util.*;
public class AccountsStore {
    private static final String FILE_NAME = "accounts.csv";
    public static List<BankAccount> loadAll() {
        List<BankAccount> list = new ArrayList<>();
        File f = new File(FILE_NAME);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length == 3) {
                    String acc = p[0].trim();
                    String pass = p[1].trim();
                    double bal = 0.0;
                    try { bal = Double.parseDouble(p[2].trim()); } catch (Exception e) { bal = 0.0; }
                    list.add(new BankAccount(acc, pass, bal));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
        return list;
    }
    public static void saveAll(List<BankAccount> accounts) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (BankAccount a : accounts) {
                pw.println(a.getAccountNo() + "," + a.getPassword() + "," + a.getBalance());
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }
    public static void saveImmediate(BankAccount account) {
        List<BankAccount> all = loadAll();
        boolean updated = false;
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getAccountNo().equals(account.getAccountNo())) {
                all.set(i, account);
                updated = true;
                break;
            }
        }
        if (!updated) all.add(account);
        saveAll(all);
    }
    public static BankAccount findByNo(List<BankAccount> accounts, String accNo) {
        for (BankAccount a : accounts) if (a.getAccountNo().equals(accNo)) return a;
        return null;
    }
}
