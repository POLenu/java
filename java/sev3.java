class PriorityThread extends Thread {
    public PriorityThread(String name) {
        super(name);
    }
 
    public void run() {
        System.out.println("Thread: " + getName() +
                           " | Priority: " + getPriority() + " | Running...");
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " - iteration " + i);
        }
    }
}
 
public class sev3 {
    public static void main(String[] args) {
        PriorityThread low    = new PriorityThread("LowPriority");
        PriorityThread normal = new PriorityThread("NormalPriority");
        PriorityThread high   = new PriorityThread("HighPriority");
 
        low.setPriority(Thread.MIN_PRIORITY);
        normal.setPriority(Thread.NORM_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);
 
        System.out.println("Starting threads...");
        low.start();
        normal.start();
        high.start();
    }
}
