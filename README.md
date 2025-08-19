# Banking Project V2

A simple console-based Java banking system with separate classes, interface-driven design, file-based persistence for accounts, transaction logging, admin features, and mini statements.

## Features
- Interface `BankingOperations` implemented by `BankAccount`
- Create Account (persisted to `accounts.csv`)
- User Login
- Deposit, Withdraw, Transfer (OTP based)
- Transaction History saved to `transactions.txt`
- Mini Statement (last 5) from in-memory queue and from file
- Change Password (persisted)
- Admin Login: view all users and all transactions
- Clean console UI, no comments or emojis

## Project Structure
```
Banking_Project_V2/
├─ BankingOperations.java
├─ BankAccount.java
├─ Authentication.java
├─ OTPGenerator.java
├─ TransactionManager.java
├─ AccountsStore.java
├─ AdminManager.java
└─ BankingApp.java
```

## How To Run (VS Code or Terminal)
1. Ensure Java (JDK 8+) is installed. Verify:
   ```bash
   java -version
   javac -version
   ```
2. Open the folder in VS Code or use terminal in the folder.
3. Compile:
   ```bash
   javac *.java
   ```
4. Run:
   ```bash
   java BankingApp
   ```

## Files Created At Runtime
- `accounts.csv` – stores accounts in `accountNo,password,balance` format.
- `transactions.txt` – appends every transaction with timestamp.

## Default Admin
- Username: `admin`
- Password: `admin123`

## Notes
- On first run, two sample accounts are seeded: `12345/pass123/10000` and `67890/pass456/5000`.
- After any balance change or password update, data is saved to `accounts.csv`.
- OTP is a random 4-digit code printed to console during transfers.
