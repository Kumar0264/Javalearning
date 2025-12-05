package constructor;

public class BankAccount {
    int accountNumber, balance;
    String holderName;

    public BankAccount(int accountNumber, String holderName, int balance){
    this.accountNumber = accountNumber;
    this.holderName= holderName;
    this.balance = balance;}

    public BankAccount(BankAccount others){
        this.accountNumber = others.accountNumber;
        this.holderName = others.holderName;
        this.balance = others.balance;

    }
    public void display(){
        System.out.println("AccountNumber:"+accountNumber);
        System.out.println("HolderName:"+holderName);
        System.out.println("Balance:"+balance);
    }
}

class main{
    public static void main(String[] args) {
        BankAccount B1 = new BankAccount(1234, "Navin", 1000);
        BankAccount B2 = new BankAccount(B1);
        B1.display();
        B2.display();
    }
}

//### 🔹 Task 2: `BankAccount` Class
//
//* Fields: `accountNumber`, `holderName`, `balance`.
//        * Provide:
//
//        * A parameterized constructor to set details.
//        * A copy constructor to create a new account with the same details.
//* In `main()`, create one account and clone it using the copy constructor.
//
//        ---