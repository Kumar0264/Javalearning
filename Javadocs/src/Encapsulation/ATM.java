package Encapsulation;
public class ATM {
    private String pin = "1234";   // sensitive data (hidden)
    private double balance = 10000;

    // Method to check balance
    public double checkBalance(String enteredPin) {
        if (validatePin(enteredPin)) {
            return balance;
        } else {
            System.out.println("Invalid PIN!");
            return 0;
        }
    }

    // Method to withdraw money
    public void withdraw(String enteredPin, double amount) {
        if (validatePin(enteredPin)) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal Successful! Amount: " + amount);
            } else {
                System.out.println("Insufficient balance!");
            }
        } else {
            System.out.println("Invalid PIN! Transaction failed.");
        }
    }

    // Method to deposit money
    public void deposit(String enteredPin, double amount) {
        if (validatePin(enteredPin)) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposit Successful! Amount: " + amount);
            } else {
                System.out.println("Invalid deposit amount!");
            }
        } else {
            System.out.println("Invalid PIN! Transaction failed.");
        }
    }

    // Private method (not accessible outside)
    private boolean validatePin(String enteredPin) {
        return enteredPin.equals(pin);
    }
}

class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();

        // User tries with wrong PIN
        atm.withdraw("0000", 2000);

        // Correct PIN
        atm.deposit("1234", 3000);
        atm.withdraw("1234", 5000);
        System.out.println("Current Balance: " + atm.checkBalance("1234"));

        // ❌ atm.pin = "9999";  // Not allowed (pin is private)
        // ❌ atm.balance = 999999;  // Not allowed
    }
}


//🔹 Key Points:
//
//pin and balance are private → cannot be accessed directly.
//
//Users can only interact via deposit(), withdraw(), checkBalance() → controlled access.
//
//validatePin() is a private helper method → completely hidden from the outside world.
//
//👉 That’s exactly how an ATM works in real life:
//
//Encapsulation = ATM machine interface
//
//Private data = Bank’s internal database
