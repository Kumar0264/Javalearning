package AccessModifiers;
class BankAccount {
    private double balance = 5000;  // private variable

    // public method to access private balance
    public double getBalance() {
        return balance;
    }

    // public method to modify private variable
    public void deposit(double amount) {
        balance += amount;
    }
}

public class Private {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        // System.out.println(acc.balance); ❌ Not allowed

        System.out.println("Balance: " + acc.getBalance()); // ✅ Allowed
        acc.deposit(2000);
        System.out.println("Updated Balance: " + acc.getBalance());
    }
}
