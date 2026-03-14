import math.Calculator;

public class main {

    public static void main(String[] args) {

        Calculator c = new Calculator();

        int sum = c.add(5, 3);
        int product = c.multiply(4, 6);

        System.out.println("Addition: " + sum);
        System.out.println("Multiplication: " + product);

        // Built-in package usage
        double squareRoot = Math.sqrt(25);
        System.out.println("Square Root of 25: " + squareRoot);

    }
}