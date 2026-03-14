import java.util.Scanner;
public class grade{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks for all subjects: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int percentage = ((a+b+c+d+e)*100)/500;
        if(percentage>=90){
            System.out.println("A");
        }
        else if(percentage>=80 && percentage<90){
            System.out.println("B");
        }
         else if(percentage>=70 &&percentage<80) {
            System.out.println("C");
        } 
        else if(percentage>=60 &&percentage<70) {
            System.out.println("D");
        }
        else if(percentage>=40 &&percentage<60) {
            System.out.println("E");
        } 
        else if(percentage>=0 &&percentage<40) {
            System.out.println("F");
        }  
        
}          
}