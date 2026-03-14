public class Fibonacci {
        public static void main(String[] args) {
            int n = 13; 
            printFibonacci(n);
        }
        
        public static void printFibonacci(int n) {
            if (n <= 0) return;
            
            long a = 0, b = 1;
            System.out.print(a);
            
            for (int i = 1; i < n; i++) {
                System.out.print(", " + b);
                long temp = a + b;
                a = b;
                b = temp;
            }
            System.out.println();
        }
    
    
}
