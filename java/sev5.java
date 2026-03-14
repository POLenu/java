class Counter {
    private int count = 0;
 
    public synchronized void increment() {
        count++;
        System.out.println(Thread.currentThread().getName() +
                           " -> Count: " + count);
    }
 
    public int getCount() { return count; }
}
class CounterThread extends Thread {
    Counter counter;
 
    public CounterThread(Counter counter, String name) {
        super(name);
        this.counter = counter;
    }
 
    public void run() {
        for (int i = 0; i < 5; i++) {
            counter.increment();
            try { Thread.sleep(100); } catch (InterruptedException e) {}
        }
    }
}
public class sev5 {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
 
        CounterThread t1 = new CounterThread(counter, "Thread-1");
        CounterThread t2 = new CounterThread(counter, "Thread-2");
 
        t1.start();
        t2.start();
        t1.join();
        t2.join();
 
        System.out.println("Final Count: " + counter.getCount());
    }
}
