public class multiplecatch {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;
            
            // ArithmeticException
            int result = a / b;

            // ArrayIndexOutOfBoundsException
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception occurred: " + e);
        
       }catch(Exception e) {
            System.out.println("Some other exception occurred: " + e);
        }

        System.out.println("Program continues...");
    }
}