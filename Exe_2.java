public class Exe_2 {
    public static void main(String[] args) {
        int base = 27;
        int exponent = 51;
        long result = 1;
        
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        
        System.out.println(base + " raised to the power of " + exponent + " is " + result);
    }
}
