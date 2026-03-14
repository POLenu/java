import java.util.HashMap;
import java.util.Map;
 
public class eighty1 {
    public static void main(String[] args) {
        HashMap<String, Integer> studentMarks = new HashMap<>();
        studentMarks.put("Alice", 88);
        studentMarks.put("Bob", 92);
        studentMarks.put("Charlie", 75);
        studentMarks.put("Diana", 95);
        studentMarks.put("Eve", 83);
 
        System.out.println("Student Marks:");
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
 
        String topStudent = "";
        int maxMarks = 0;
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            if (entry.getValue() > maxMarks) {
                maxMarks = entry.getValue();
                topStudent = entry.getKey();
            }
        }
 
        System.out.println("\nTop Student: " + topStudent +
                           " with " + maxMarks + " marks");
    }
}
