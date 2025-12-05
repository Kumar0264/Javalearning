package Abstraction;
interface ATM {
    void withdraw(double amount);
    void deposit(double amount);
}

class SBIATM implements ATM {
    public void withdraw(double amount) {
        System.out.println("SBI ATM Withdrawal: " + amount);
    }
    public void deposit(double amount) {
        System.out.println("SBI ATM Deposit: " + amount);
    }
}

class CanaraBank implements ATM{
    public void withdraw(double amount) {
        System.out.println("Canara ATM Withdrawal: " + amount);
    }
    public void deposit(double amount) {
        System.out.println("Canara ATM Deposit: " + amount);
    }
}

public class InterfaceClass {
    public static void main(String[] args) {
        ATM atm = new SBIATM();
        ATM atm1 = new CanaraBank();// abstraction
        atm.deposit(1000);
        atm.withdraw(500);
        atm1.deposit(10000);
        atm1.withdraw(5000);

    }
}

