package Polymorphism;
// Parent Class
class Account {
    String accountNumber;
    double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Overloaded deposit methods (Compile-time Polymorphism) //2000
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void deposit(double amount, String source) {          // 1000 UPi
        balance += amount;
        System.out.println("Deposited: " + amount + " via " + source);
    }

    void displayBalance() {
        System.out.println("Account: " + accountNumber + " | Balance: " + balance);
    }

    // Withdraw (to be overridden)
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

// Child Class - Savings Account
class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    // Overriding withdraw (different rule for savings account)
    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Savings Account Withdrawn: " + amount);
        } else {
            System.out.println("Not enough funds in savings!");
        }
    }
}

//class SuperSavings extends SavingsAccount{
//
//    SuperSavings(String accountNumber, double balance, double interestRate) {
//        super(accountNumber, balance, interestRate);
//    }
//
//    void display(){
//
//    }
//
//}

// Child Class - Current Account
class CurrentAccount extends Account {
    double overdraftLimit;

    CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // Overriding withdraw (current allows overdraft)
    @Override
    void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Current Account Withdrawn: " + amount);
        } else {
            System.out.println("Exceeds overdraft limit!");

        }
    }
}

// Main
public class Main6 {
    public static void main(String[] args) {
        // Using Savings Account
        SavingsAccount sAcc = new SavingsAccount("S001", 5000, 0.05);
        sAcc.deposit(2000); // normal deposit
        sAcc.deposit(1000, "UPI"); // overloaded deposit
        sAcc.addInterest();
        sAcc.withdraw(3000); // overridden method
        sAcc.displayBalance();

        System.out.println("----------------");

        // Using Current Account
        CurrentAccount cAcc = new CurrentAccount("C001", 2000, 1000);
        cAcc.deposit(1500);
        cAcc.displayBalance();
        cAcc.withdraw(2500);
        cAcc.displayBalance();// overridden method
        cAcc.withdraw(4000); // overdraft exceeds
        cAcc.displayBalance();

        System.out.println("----------------");

        // Polymorphism: Parent reference → Child object
        Account acc = new SavingsAccount("S002", 3000, 0.04);
        acc.withdraw(1000); // Calls SavingsAccount's withdraw

        acc = new CurrentAccount("C002", 1000, 500);
        acc.withdraw(1200); // Calls CurrentAccount's withdraw
    }
}



//| Feature          | **Overloading**          | **Overriding**              |
//| ---------------- | ------------------------ | --------------------------- |
//| **Polymorphism** | Compile-time             | Runtime                     |
//| **Method name**  | Same                     | Same                        |
//| **Parameters**   | Must be different        | Must be same                |
//| **Return type**  | Can be same or different | Must be same (or covariant) |
//| **Class**        | Same class               | Parent-child relationship   |