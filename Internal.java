import java.util.*;

interface P{
    void processPayment(double a);
    void displayPaymentDetails();
}

class CC implements P{
    String c,h;
    CC(String c,String h){
        this.c=c;
        this.h=h;
    }
    public void processPayment(double a){
        System.out.println("CC "+a);
    }
    public void displayPaymentDetails(){
        System.out.println(c+" "+h);
    }
}

class DC implements P{
    String c,b;
    DC(String c,String b){
        this.c=c;
        this.b=b;
    }
    public void processPayment(double a){
        System.out.println("DC "+a);
    }
    public void displayPaymentDetails(){
        System.out.println(c+" "+b);
    }
}

class UPI implements P{
    String u,n;
    UPI(String u,String n){
        this.u=u;
        this.n=n;
    }
    public void processPayment(double a){
        System.out.println("UPI "+a);
    }
    public void displayPaymentDetails(){
        System.out.println(u+" "+n);
    }
}

public class Internal{    
    public static void main(String[] a){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Mode: ");
        int ch = s.nextInt();
        P p;
        double am;
        System.out.println("Enter the Credentials: ");
        if(ch==1){
            System.out.println("[Selected Mode = Credit Card]");
            p=new CC(s.next(), s.next());
        }else if(ch==2){
            System.out.println("[Selected Mode = Debit Card]");
            p=new DC(s.next(), s.next());
        }else{
            System.out.println("[Selected Mode = UPI]");
            p=new UPI(s.next(), s.next());
        }
        System.out.println("Enter the Amount: ");
        am = s.nextDouble();
        p.processPayment(am);
        p.displayPaymentDetails();
    }
}