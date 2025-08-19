import java.util.*;
public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<BankAccount> accounts = AccountsStore.loadAll();
        if (accounts.isEmpty()) {
            accounts.add(new BankAccount("12345", "pass123", 10000));
            accounts.add(new BankAccount("67890", "pass456", 5000));
            AccountsStore.saveAll(accounts);
        }
        while (true) {
            System.out.println("\n--- Banking Project V2 ---");
            System.out.println("1. Create Account");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = readInt(sc);
            if (choice == 1) {
                createAccount(sc, accounts);
            } else if (choice == 2) {
                userLogin(sc, accounts);
            } else if (choice == 3) {
                adminFlow(sc, accounts);
            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
    private static void createAccount(Scanner sc, List<BankAccount> accounts) {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        if (AccountsStore.findByNo(accounts, accNo) != null) {
            System.out.println("Account already exists.");
            return;
        }
        System.out.print("Set Password: ");
        String pwd = sc.nextLine();
        System.out.print("Initial Deposit: ");
        double dep = readDouble(sc);
        BankAccount a = new BankAccount(accNo, pwd, dep);
        accounts.add(a);
        AccountsStore.saveAll(accounts);
        TransactionManager.recordTransaction(accNo, "Account Opened", dep);
        System.out.println("Account created.");
    }
    private static void userLogin(Scanner sc, List<BankAccount> accounts) {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();
        BankAccount user = Authentication.login(accNo, pwd, accounts);
        if (user == null) {
            System.out.println("Invalid credentials.");
            return;
        }
        System.out.println("Login successful.");
        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Check Balance");
            System.out.println("5. View Transactions (from file)");
            System.out.println("6. Mini Statement (in-memory)");
            System.out.println("7. Mini Statement (from file)");
            System.out.println("8. Change Password");
            System.out.println("9. Logout");
            System.out.print("Choose: ");
            int opt = readInt(sc);
            if (opt == 1) {
                System.out.print("Amount: ");
                double amt = readDouble(sc);
                user.deposit(amt);
            } else if (opt == 2) {
                System.out.print("Amount: ");
                double amt = readDouble(sc);
                user.withdraw(amt);
            } else if (opt == 3) {
                System.out.print("Target Account: ");
                String t = sc.nextLine();
                BankAccount target = AccountsStore.findByNo(accounts, t);
                if (target == null) {
                    System.out.println("Target account not found.");
                } else {
                    System.out.print("Amount: ");
                    double amt = readDouble(sc);
                    user.transfer(target, amt);
                }
            } else if (opt == 4) {
                System.out.println("Balance: " + user.getBalance());
            } else if (opt == 5) {
                TransactionManager.viewTransactions(user.getAccountNo());
            } else if (opt == 6) {
                user.printMiniStatement();
            } else if (opt == 7) {
                TransactionManager.viewMiniStatementFromFile(user.getAccountNo());
            } else if (opt == 8) {
                System.out.print("New Password: ");
                String np = sc.nextLine();
                user.setPassword(np);
                AccountsStore.saveImmediate(user);
                System.out.println("Password updated.");
            } else if (opt == 9) {
                System.out.println("Logged out.");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }
    private static void adminFlow(Scanner sc, List<BankAccount> accounts) {
        System.out.print("Admin Username: ");
        String u = sc.nextLine();
        System.out.print("Admin Password: ");
        String p = sc.nextLine();
        if (!Authentication.adminLogin(u, p)) {
            System.out.println("Invalid admin credentials.");
            return;
        }
        System.out.println("Admin login successful.");
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View All Users");
            System.out.println("2. View All Transactions");
            System.out.println("3. Back");
            System.out.print("Choose: ");
            int c = readInt(sc);
            if (c == 1) {
                AdminManager.showAllUsers(accounts);
            } else if (c == 2) {
                AdminManager.showAllTransactions();
            } else if (c == 3) {
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }
    private static int readInt(Scanner sc) {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Enter a valid number: "); }
        }
    }
    private static double readDouble(Scanner sc) {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Enter a valid amount: "); }
        }
    }
}
