import java.util.LinkedList;
 
public class eighty3 {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(40);
        list.add(50);
        System.out.println("After initial add: " + list);
 
        list.addFirst(5);
        System.out.println("After addFirst(5): " + list);
 
        list.addLast(60);
        System.out.println("After addLast(60): " + list);
 
        list.add(3, 30);
        System.out.println("After add at index 3 (30): " + list);
 
        list.remove(Integer.valueOf(20));
        System.out.println("After removing 20: " + list);
 
        System.out.println("Final List: " + list);
        System.out.println("Size: " + list.size());
    }
}
