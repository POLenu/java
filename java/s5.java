interface Payment {
    void pay(double amount);
    String getPaymentMethod();
}
 
class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " in Cash.");
    }
    public String getPaymentMethod() { return "Cash"; }
}
 
class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " via Card.");
    }
    public String getPaymentMethod() { return "Credit/Debit Card"; }
}
 
class UPIPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " via UPI.");
    }
    public String getPaymentMethod() { return "UPI"; }
}
 
public class s5 {
    public static void main(String[] args) {
        Payment[] payments = {
            new CashPayment(),
            new CardPayment(),
            new UPIPayment()
        };
        for (Payment p : payments) {
            System.out.println("Method: " + p.getPaymentMethod());
            p.pay(500.0);
        }
    }
}
