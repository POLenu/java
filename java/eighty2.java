import java.util.TreeSet;
 
public class eighty2 {
    public static void main(String[] args) {
        TreeSet<String> names = new TreeSet<>();
        names.add("Charlie");
        names.add("Alice");
        names.add("Eve");
        names.add("Bob");
        names.add("Alice"); // duplicate
        names.add("Diana");
        names.add("Bob");   // duplicate
 
        System.out.println("Elements in Sorted Order: " + names);
        System.out.println("First Element: " + names.first());
        System.out.println("Last Element: " + names.last());
        System.out.println("Total unique elements: " + names.size());
    }
}
