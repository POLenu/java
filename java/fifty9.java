import java.util.ArrayList;
public class fifty9 {
    public static void main(String[] args) {
        // Creating an ArrayList
        ArrayList<String> fruits = new ArrayList<>();
        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");
        System.out.println("Initial List: " + fruits);
        // Accessing element
        System.out.println("First fruit: " + fruits.get(0));

        // Modifying element
        fruits.set(1, "Grapes");
        System.out.println("After modification: " + fruits);
        // Removing element
        fruits.remove("Mango");
        System.out.println("After removal: " + fruits);
        // Displaying list using loop
        System.out.println("Fruits in the list:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        // Size of ArrayList
        System.out.println("Total elements: " + fruits.size());
    }}
