import java.util.Scanner;

class ternary{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter two numbers:");
 
       int a =sc.nextInt();
       int b =sc.nextInt();
       int s = (a>b)?a:b;
       System.out.println("the larger number is: "+s);

    }
}