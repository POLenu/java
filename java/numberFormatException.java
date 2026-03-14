public class numberFormatException {
    public static void main(String[] args) {
        String s = "abc";
        System.out.println("Trying to convert the string " + s + " to an integer.");

        try {
            int num = Integer.parseInt(s);
            System.out.println("Converted number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Exception thrown: " + e);
        }
    }
}