public class Priority {

    public static void main(String[] args) {

        // Create three threads with simple tasks
        Thread t1 = new Thread(new Worker(), "LowPriorityThread");
        Thread t2 = new Thread(new Worker(), "MediumPriorityThread");
        Thread t3 = new Thread(new Worker(), "HighPriorityThread");

        // Set priorities
        t1.setPriority(Thread.MIN_PRIORITY);    // 1
        t2.setPriority(Thread.NORM_PRIORITY);   // 5
        t3.setPriority(Thread.MAX_PRIORITY);    // 10

        // Print priorities (using getPriority)
        System.out.println(t1.getName() + " Priority: " + t1.getPriority());
        System.out.println(t2.getName() + " Priority: " + t2.getPriority());
        System.out.println(t3.getName() + " Priority: " + t3.getPriority());

        // Start threads
        t1.start();
        t2.start();
        t3.start();
    }
}

class Worker implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() 
                               + " - Count: " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}
