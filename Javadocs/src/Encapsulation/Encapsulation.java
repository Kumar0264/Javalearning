package Encapsulation;

class BankAccount {
    private String accountNumber;  // private data
    private double balance;

    // Constructor
    public BankAccount(String accNum, double balance) {
        this.accountNumber = accNum;
        this.balance = balance;
    }

    // Getter for balance (read-only)
    public double getBalance() {
        return balance;
    }

    // Setter with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Another controlled setter
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("12345", 5000);

        acc.deposit(2000);          // allowed
        acc.withdraw(1000);         // allowed
        System.out.println("Balance: " + acc.getBalance());

        // ❌ acc.balance = 999999;   // Not allowed (private variable)
    }
}


//Encapsulation = Data hiding + Controlled access via getters/setters.

/*What is Encapsulation?

Encapsulation in Java is the process of binding data (variables) and methods (functions) into a single unit (class) and restricting direct access to that data.

Data members are usually marked as private.

Access is given through public getters and setters.

In simple words → It hides the internal details of how data is stored/modified and exposes only what’s necessary.

🔹 Why do we use Encapsulation? (Uses / Advantages)

Data Hiding

Prevents direct access to sensitive data.

Example: You don’t want users to set a negative age for a student.

Controlled Access

Getters/setters allow you to control what goes in and out.

You can add validation logic in setters.

Flexibility & Maintainability

If the internal implementation changes, the outside code doesn’t break since it only talks to getters/setters.

Improved Security

Helps protect sensitive data like passwords, account balance, etc.

Reusability & Modularity

Classes can be reused safely without exposing unnecessary details.*/