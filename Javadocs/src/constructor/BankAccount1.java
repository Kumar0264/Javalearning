package constructor;

public class BankAccount1 {
    String accountHolder;
    int accountNumber;
    double balance;

    // 1. Default constructor
    public BankAccount1() {
        System.out.println("Default Constructor Called");
        accountHolder = "Unknown";
        accountNumber = 0;
        balance = 0.0;
    }

    // 2. Parameterized constructor
    public BankAccount1(String accountHolder, int accountNumber, double balance) {
        System.out.println("Parameterized Constructor Called");
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // 3. Overloading (only name + accountNumber, balance defaults to 0)
    public BankAccount1(String accountHolder, int accountNumber) {
        System.out.println("Overloaded Constructor Called");
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    // 4. Copy constructor
    public BankAccount1(BankAccount1 other) {
        System.out.println("Copy Constructor Called");
        this.accountHolder = other.accountHolder;
        this.accountNumber = other.accountNumber;
        this.balance = other.balance;
    }

    // Display method
    public void display() {
        System.out.println("Account Holder: " + accountHolder +
                ", Account No: " + accountNumber +
                ", Balance: " + balance);
    }

    public static void main(String[] args) {
        // Default constructor
        BankAccount1 acc1 = new BankAccount1();
        acc1.display();

        // Parameterized constructor
        BankAccount1 acc2 = new BankAccount1("Alice", 101, 5000.0);
        acc2.display();

        // Overloaded constructor
        BankAccount1 acc3 = new BankAccount1("Bob", 102);
        acc3.display();

        // Copy constructor
        BankAccount1 acc4 = new BankAccount1(acc2);
        acc4.display();
    }
}

