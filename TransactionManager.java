import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;
import java.util.LinkedList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionManager {
    private static final String FILE_NAME = "transactions.txt";
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static void recordTransaction(String accountNo, String action, double amount) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            String ts = LocalDateTime.now().format(FMT);
            fw.write(ts + " | Account: " + accountNo + " | " + action + " | Amount: " + amount + "\n");
        } catch (IOException e) {
            System.out.println("Error recording transaction: " + e.getMessage());
        }
    }
    public static void viewTransactions(String accountNo) {
        try (Scanner sc = new Scanner(new File(FILE_NAME))) {
            boolean found = false;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (accountNo == null || accountNo.isEmpty() || line.contains("Account: " + accountNo)) {
                    System.out.println(line);
                    found = true;
                }
            }
            if (!found) System.out.println("No transactions found.");
        } catch (IOException e) {
            System.out.println("Error reading transactions: " + e.getMessage());
        }
    }
    public static void viewMiniStatementFromFile(String accountNo) {
        try (Scanner sc = new Scanner(new File(FILE_NAME))) {
            LinkedList<String> q = new LinkedList<>();
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.contains("Account: " + accountNo)) {
                    q.add(line);
                    if (q.size() > 5) q.removeFirst();
                }
            }
            if (q.isEmpty()) {
                System.out.println("No transactions found.");
            } else {
                System.out.println("--- Last 5 Transactions (from file) ---");
                for (String s : q) System.out.println(s);
            }
        } catch (IOException e) {
            System.out.println("Error reading transactions: " + e.getMessage());
        }
    }
}
