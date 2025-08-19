public class Authentication {
    public static BankAccount login(String accNo, String password, java.util.List<BankAccount> accounts) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNo().equals(accNo) && acc.getPassword().equals(password)) return acc;
        }
        return null;
    }
    public static boolean adminLogin(String user, String pass) {
        return user.equals("admin") && pass.equals("admin123");
    }
}
