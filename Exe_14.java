public class Exe_14 {
    public static void main(String[] args) {
        int n = 111;
        
        System.out.println("Natural numbers from 1 to " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        
        System.out.println("\n\nNatural numbers in reverse from " + n + " to 1:");
        for (int i = n; i >= 1; i--) {
            System.out.print(i + " ");
        }
    }
}
