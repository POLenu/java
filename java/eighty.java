import java.util.ArrayList;
import java.util.LinkedHashSet;
 
public class eighty {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(25);
        list.add(30);
        list.add(10); // duplicate
        list.add(45);
        list.add(25); // duplicate
        list.add(60);
        list.add(75);
        list.add(30); // duplicate
        list.add(90);
 
        System.out.println("Original List: " + list);
 
        LinkedHashSet<Integer> set = new LinkedHashSet<>(list);
        list = new ArrayList<>(set);
 
        System.out.println("List after removing duplicates: " + list);
        System.out.println("Total elements: " + list.size());
    }
}
