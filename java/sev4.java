class PrintNumbers extends Thread {
    public void run() {
        System.out.println("PrintNumbers Thread started.");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }
    }
} 
class PrintSquares extends Thread {
    public void run() {
        System.out.println("PrintSquares Thread started.");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Square of " + i + " = " + (i * i));
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }
    }
}
class PrintCubes extends Thread {
    public void run() {
        System.out.println("PrintCubes Thread started.");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Cube of " + i + " = " + (i * i * i));
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }
    }
}
public class sev4 {
    public static void main(String[] args) {
        new PrintNumbers().start();
        new PrintSquares().start();
        new PrintCubes().start();
    }
}
