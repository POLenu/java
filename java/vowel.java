//Write a program to check if an input character is vowel or constant; if it is none, display error.
import java.util.Scanner;

class vowel{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter characater:");
        char chc =obj.next().charAt(0);

        if (chc == 'a'|| chc == 'e'||chc == 'i'||chc == 'o'||chc == 'u' ){
            System.out.println("the character is vowel");
            
        }
        else{
             System.out.println("the character is consonent");
        }
    }
}