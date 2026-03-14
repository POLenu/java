import bank.BankAccount;

public class main {

    public static void main(String[] args) {

        BankAccount acc = new BankAccount("ACC001", "John", 5000.0);

        acc.display();

        acc.deposit(2000);

        acc.withdraw(1500);

        acc.display();

    }

}