class SleepThread extends Thread {
    String name;
    public SleepThread(String name) { this.name = name; }
 
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " - Count: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
class YieldThread extends Thread {
    String name;
    public YieldThread(String name) { this.name = name; }
 
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " - Count: " + i);
            Thread.yield();
        }
    }
}
public class seventy1 {
    public static void main(String[] args) {
        SleepThread t1 = new SleepThread("SleepThread-1");
        SleepThread t2 = new SleepThread("SleepThread-2");
        t1.start();
        t2.start();
 
        YieldThread y1 = new YieldThread("YieldThread-1");
        YieldThread y2 = new YieldThread("YieldThread-2");
        y1.start();
        y2.start();
    }
}

