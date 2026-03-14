public class arrayIndexOutOfBoundsException {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        try {
            
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
          System.out.println("exception thrown :"+ e);
        }
    }
}