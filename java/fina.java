public class fina {
    public static void main(String[] args) {
        try {
            int data = 5 / 0;
        } finally {
            System.out.println("This block always executes.");
        }
    }
}