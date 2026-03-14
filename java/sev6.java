class SharedResource {
    int value = 0;
 
    public void update(String threadName, int val) {
        synchronized (this) {
            System.out.println(threadName + " acquired lock.");
            value += val;
            System.out.println(threadName + " updated value to: " + value);
            try { Thread.sleep(500); } catch (InterruptedException e) {
                System.out.println(threadName + " was interrupted!");
            }
            System.out.println(threadName + " released lock.");
        }
    }
}
class WorkerThread extends Thread {
    SharedResource resource;
    int val;
 
    public WorkerThread(SharedResource res, int val, String name) {
        super(name);
        this.resource = res;
        this.val = val;
    }
 
    public void run() {
        resource.update(getName(), val);
    }
}
 
public class sev6 {
    public static void main(String[] args) throws InterruptedException {
        SharedResource res = new SharedResource();
        WorkerThread t1 = new WorkerThread(res, 10, "Thread-1");
        WorkerThread t2 = new WorkerThread(res, 20, "Thread-2");
        t1.start();
        Thread.sleep(200);
        t2.start();
        t1.interrupt();
        t1.join();
        t2.join();
        System.out.println("Final Value: " + res.value);
    }
}
