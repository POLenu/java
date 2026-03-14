import java.util.Scanner;

class stringsequalornot{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two strings ");
        String a = sc.nextLine();
        String b = sc.nextLine();
        System.out.println(a.equals(b));
        System.out.println(a.equalsIgnoreCase(b));
       
        
}          
}