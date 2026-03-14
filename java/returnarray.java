public class returnarray {
    static int[] getArray() {
        int[] data = {10, 20, 30, 40, 50}; 
        return data; 
    }

    public static void main(String[] args) {
        int[] myList = getArray();
        System.out.println("Array elements:");
        for (int x : myList) {
            System.out.print(x + " ");
        }
    }
}