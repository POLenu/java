public class Exe_19 {
    public static long factorial(int number) {
        if (number == 0) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static void main(String[] args) {
        int number = 18; 
        long result = factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
    }
}
