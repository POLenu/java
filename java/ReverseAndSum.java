import java.util.Scanner;
public class ReverseAndSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int reverse = 0;
        int sum = 0;
        int temp = num;
        while (temp != 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            sum = sum + digit;
            temp = temp / 10;
        }
        System.out.println("Reversed number: " + reverse);
        System.out.println("Sum of digits: " + sum);
    }}
