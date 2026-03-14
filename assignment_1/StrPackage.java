import java.util.Scanner;

public class StrPackage {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String sx;
        int ch;

        System.out.print("Enter base string: ");
        sx = sc.nextLine();

        do {
            System.out.println("\n--- STRING METHOD MENU ---");
            System.out.println("1  charAt(int index)");
            System.out.println("2  compareTo(Object o)");
            System.out.println("3  compareTo(String s)");
            System.out.println("4  compareToIgnoreCase(String s)");
            System.out.println("5  concat(String s)");
            System.out.println("6  endsWith(String suffix)");
            System.out.println("7  equals(Object o)");
            System.out.println("8  indexOf(int ch)");
            System.out.println("9  lastIndexOf(int ch)");
            System.out.println("10 length()");
            System.out.println("11 toLowerCase()");
            System.out.println("12 toUpperCase()");
            System.out.println("13 trim()");
            System.out.println("0  Exit");

            System.out.print("Choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1 -> {
                    System.out.print("Index: ");
                    int ix = sc.nextInt();
                    System.out.println("Result: " + sx.charAt(ix));
                    // can also use manual char access via char[]
                }

                case 2 -> {
                    System.out.print("Compare string: ");
                    String s2 = sc.nextLine();
                    System.out.println("Result: " + sx.compareTo(s2));
                    // possible to use equals() for equality only
                }

                case 3 -> {
                    System.out.print("Compare string: ");
                    String s3 = sc.nextLine();
                    System.out.println("Result: " + sx.compareTo(s3));
                }

                case 4 -> {
                    System.out.print("Compare (ignore case): ");
                    String s4 = sc.nextLine();
                    System.out.println("Result: " + sx.compareToIgnoreCase(s4));
                }

                case 5 -> {
                    System.out.print("Append string: ");
                    String s5 = sc.nextLine();
                    System.out.println("Result: " + sx.concat(s5));
                    // + operator can also work
                }

                case 6 -> {
                    System.out.print("Suffix: ");
                    String sf = sc.nextLine();
                    System.out.println("Result: " + sx.endsWith(sf));
                }

                case 7 -> {
                    System.out.print("Compare string: ");
                    String s7 = sc.nextLine();
                    System.out.println("Result: " + sx.equals(s7));
                    // Alternate: equalsIgnoreCase()
                }

                case 8 -> {
                    System.out.print("Character: ");
                    char c8 = sc.nextLine().charAt(0);
                    System.out.println("Result: " + sx.indexOf(c8));
                }

                case 9 -> {
                    System.out.print("Character: ");
                    char c9 = sc.nextLine().charAt(0);
                    System.out.println("Result: " + sx.lastIndexOf(c9));
                }

                case 10 -> {
                    System.out.println("Length: " + sx.length());
                }

                case 11 -> {
                    System.out.println("Lowercase: " + sx.toLowerCase());
                }

                case 12 -> {
                    System.out.println("Uppercase: " + sx.toUpperCase());
                }

                case 13 -> {
                    System.out.println("Trimmed: [" + sx.trim() + "]");
                    // Alternate: regex replace for spaces
                }

                case 0 -> System.out.println("Exited.");

                default -> System.out.println("Invalid option.");
            }

        } while (ch != 0);

        sc.close();
    }
}

