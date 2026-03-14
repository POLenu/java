// public class Exe_21 {
//     public static void main(String[] args) {
//         java.util.Scanner scanner = new java.util.Scanner(System.in);
//         int positive = 0, negative = 0, zeros = 0;
//         String continueInput;
        
//         do {
//             System.out.print("Enter a number: ");
//             int number = scanner.nextInt();
//             scanner.nextLine(); // consume newline
            
//             if (number > 0) {
//                 positive++;
//             } else if (number < 0) {
//                 negative++;
//             } else {
//                 zeros++;
//             }
            
//             System.out.print("Do you want to enter another number? (yes/no): ");
//             continueInput = scanner.nextLine().toLowerCase();
//         } while (continueInput.equals("yes") || continueInput.equals("y"));
        
//         System.out.println("\nPositive numbers: " + positive);
//         System.out.println("Negative numbers: " + negative);
//         System.out.println("Zeros: " + zeros);
//         scanner.close();
//     }
// }



import java.util.Scanner;

public class Exe_21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int positive = 0, negative = 0, zero = 0;
        char choice;

        do {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            if (num > 0)
                positive++;
            else if (num < 0)
                negative++;
            else
                zero++;

            System.out.print("Enter another number? (y/n): ");
            choice = sc.next().toLowerCase().charAt(0);

        } while (choice == 'y');

        System.out.println("\nPositive numbers: " + positive);
        System.out.println("Negative numbers: " + negative);
        System.out.println("Zeros: " + zero);

        sc.close();
    }
}
