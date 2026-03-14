class WorkerThread extends Thread {
    private String taskName;
 
    public WorkerThread(String taskName) {
        this.taskName = taskName;
    }
 
    public void run() {
        System.out.println(taskName + " started.");
        for (int i = 1; i <= 3; i++) {
            System.out.println(taskName + " processing step " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
        System.out.println(taskName + " completed.");
    }
}
 
public class sev2 {
    public static void main(String[] args) throws InterruptedException {
        WorkerThread t1 = new WorkerThread("Task-1");
        WorkerThread t2 = new WorkerThread("Task-2");
        WorkerThread t3 = new WorkerThread("Task-3");
 
        t1.start();
        t1.join();
 
        t2.start();
        t2.join();
 
        t3.start();
        t3.join();
 
        System.out.println("All tasks completed.");
    }
}
