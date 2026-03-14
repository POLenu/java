
package bank;

public class BankAccount {

    private String accountNumber;
    private String owner;
    private double balance;

    public BankAccount(String accNo, String owner, double balance) {
        this.accountNumber = accNo;
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } 
        else {
            System.out.println("Insufficient balance!");
        }
    }

    public void display() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Owner: " + owner);
        System.out.println("Balance: " + balance);
    }

}