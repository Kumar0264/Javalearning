package Abstraction;

// Abstract class (Blueprint)
abstract class ATM2 {
    // Abstract methods (Only declare, no body)
    abstract void withdraw(double amount);
    abstract void deposit(double amount);
    abstract void checkBalance();
}

// Implementation (Real working)
class BankATM extends ATM2 {
    private double balance = 10000; // Encapsulation (data hidden)

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    @Override
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    @Override
    void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}

// Main class (User uses only abstraction)
public class ATM1 {
    public static void main(String[] args) {
        ATM2 atm = new BankATM(); // Reference is abstract, object is real
        atm.checkBalance();
        atm.withdraw(2000);
        atm.deposit(5000);
        atm.checkBalance();
    }
}



//🔹 1. Abstraction (Concept)
//
//Think of an ATM:
//
//You see only options: Withdraw, Deposit, Check Balance.
//
//You don’t know the internal code that connects to the bank database.
//👉 This is Abstraction → show what actions are possible, hide how they work.
//
//🔹 2. Implementing with abstract (Keyword)
//
//We’ll use abstract class to define the ATM operations (only the idea).
//Then, we’ll create a subclass (BankATM) that provides the actual implementation.


//3. How This Shows Abstraction
//
//ATM class → Defines what an ATM can do (methods).
//
//BankATM class → Defines how it is actually done.
//
//User (Main) → Interacts only with atm.withdraw(), atm.deposit() etc., without knowing the backend logic.
//
//👉 So here:
//
//Abstraction (concept) = Hiding bank logic, showing only ATM functions.
//
//abstract (keyword) = Used in abstract class ATM and abstract methods.