import java.util.List;
public class AdminManager {
    public static void showAllUsers(List<BankAccount> accounts) {
        System.out.println("--- All Users Balance ---");
        for (BankAccount a : accounts) {
            System.out.println("Account: " + a.getAccountNo() + " | Balance: " + a.getBalance());
        }
    }
    public static void showAllTransactions() {
        TransactionManager.viewTransactions("");
    }
}
