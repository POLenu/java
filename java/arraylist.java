import java.util.ArrayList;

class arraylist {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.remove("B");
        list.set(0,"Z");
        System.out.println(list);
        list.clear();
        System.out.println(list);
    }
}
