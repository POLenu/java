
import java.util.Scanner;


public class fibo {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter the number");
       int n = sc.nextInt();

       int a=0 ,b=1;
       for(int i =0;i<n;i++){
        System.out.println(a);
        int sum = a +b;
        a =b;
        b= sum;
       }

    }
}