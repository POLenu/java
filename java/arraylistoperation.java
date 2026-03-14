import java.util.ArrayList;
public class arraylistoperation {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");    
        list.set(0, "Mango"); 
        list.remove(0);      
        list.clear();        
        System.out.println("Size: " + list.size());
    }
}
