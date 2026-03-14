public class arrayaspara {
    static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num + " ");
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30};
        printArray(arr);
    }
}