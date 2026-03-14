import java.util.Scanner;

class reverseNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int n =sc.nextInt();
        while( n!=0){
            int b =n%10;
            System.out.print(b);
            n/=10;

        }
         
    }
}