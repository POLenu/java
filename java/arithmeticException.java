
public class arithmeticException{
    public static void main(String[] args) {
        int num = 10;
        int den = 0;
        try {
            int result = num/den;
        } catch (ArithmeticException e) {
            System.out.println("exception thrown-->"+e);
        }
    }
}