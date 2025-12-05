package Methods;
public class Bank {

    // Method to check balance
    public static void checkBalance(int balance) {
        System.out.println("Your balance is: " + balance);
    }

    // Method to deposit money
    public static int deposit(int balance, int amount) {
        balance += amount;
        return balance;
    }

    // Method to withdraw money
    public static int withdraw(int balance, int amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
        }
        return balance;
    }

    public static void main(String[] args) {
        int balance = 1000;

        checkBalance(balance);
        balance = deposit(balance, 500);
        checkBalance(balance);
        balance = withdraw(balance, 700);
        checkBalance(balance);
    }
}
