import java.util.LinkedList;
import java.util.Queue;

public class BankAccount implements BankingOperations {
    private String accountNo;
    private String password;
    private double balance;
    private Queue<String> mini;
    public BankAccount(String accountNo, String password, double balance) {
        this.accountNo = accountNo;
        this.password = password;
        this.balance = balance;
        this.mini = new LinkedList<>();
    }
    public String getAccountNo() {
        return accountNo;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String newPassword) {
        this.password = newPassword;
    }
    public double getBalance() {
        return balance;
    }
    private void addMini(String record) {
        if (mini.size() == 5) mini.poll();
        mini.offer(record);
    }
    public void printMiniStatement() {
        if (mini.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("--- Mini Statement (Last 5 Transactions) ---");
            for (String s : mini) System.out.println(s);
        }
    }
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
            addMini("Deposited: " + amount);
            TransactionManager.recordTransaction(accountNo, "Deposit", amount);
            AccountsStore.saveImmediate(this);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            addMini("Withdrawn: " + amount);
            TransactionManager.recordTransaction(accountNo, "Withdrawal", amount);
            AccountsStore.saveImmediate(this);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
    @Override
    public void transfer(BankAccount target, double amount) {
        if (amount > 0 && amount <= balance) {
            int otp = OTPGenerator.generateOTP();
            System.out.println("OTP generated: " + otp);
            System.out.print("Enter OTP to confirm transfer: ");
            java.util.Scanner sc = new java.util.Scanner(System.in);
            int enteredOtp = sc.nextInt();
            if (enteredOtp == otp) {
                balance -= amount;
                target.balance += amount;
                System.out.println("Transfer successful. Amount: " + amount);
                addMini("Transferred: " + amount + " to " + target.getAccountNo());
                target.addMini("Received: " + amount + " from " + this.getAccountNo());
                TransactionManager.recordTransaction(accountNo, "Transfer to " + target.getAccountNo(), amount);
                TransactionManager.recordTransaction(target.getAccountNo(), "Received from " + accountNo, amount);
                AccountsStore.saveImmediate(this);
                AccountsStore.saveImmediate(target);
            } else {
                System.out.println("Incorrect OTP. Transfer failed.");
            }
        } else {
            System.out.println("Transfer failed: Invalid amount or insufficient balance.");
        }
    }
}
