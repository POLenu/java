import java.util.Scanner;

public class Exe_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        int reversed = 0;
        int sum = 0;
        int temp = number;
        
        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            sum += digit;
            temp /= 10;
        }
        
        System.out.println("Original number: " + number);
        System.out.println("Reversed number: " + reversed);
        System.out.println("Sum of digits: " + sum);
        
        sc.close();
    }
}
