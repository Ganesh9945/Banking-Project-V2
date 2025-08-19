public interface BankingOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void transfer(BankAccount target, double amount);
}
