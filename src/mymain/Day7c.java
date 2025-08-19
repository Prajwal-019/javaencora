package mymain;

class WorkerThread extends Thread {

    private String name;

    public WorkerThread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println("WorkerThread is running: " + Thread.currentThread().getName());
        for (int i = 0; i <= 5; i++) {
            System.out.println("High Priority thread " + i);
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("WorkerThread interrupted");
            }
        }
    }
}

class WorkerThreadTwo implements Runnable {
    @Override
    public void run() {
        System.out.println("WorkerThreadTwo is running: " + Thread.currentThread().getName());
        for (int i = 0; i <= 5; i++) {
            System.out.println("Low Priority thread " + i);
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("WorkerThreadTwo interrupted");
            }
        }
    }
}

// ✅ Added WorkerThreadThree
class WorkerThreadThree implements Runnable {
    @Override
    public void run() {
        System.out.println("WorkerThreadThree is running: " + Thread.currentThread().getName());
        for (int i = 0; i <= 5; i++) {
            System.out.println("Medium Priority thread " + i);
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("WorkerThreadThree interrupted");
            }
        }
    }
}

public class Day7c {
    public static void main(String[] args) {
        // Thread by extending Thread class
        var workerThread = new WorkerThread("Worker Thread One");
        workerThread.setPriority(Thread.MAX_PRIORITY);
        workerThread.start();

        // Thread by implementing Runnable
        var workerThread2 = new WorkerThreadTwo();
        Thread myThread = new Thread(workerThread2, "LowPriorityThread");
        myThread.setPriority(Thread.MIN_PRIORITY);
        myThread.start();

        // Lambda thread
        var myThread2 = new Thread(() -> {
            System.out.println("Lambda function thread is running: " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Lambda thread interrupted");
            }
        }, "LambdaThread");
        myThread2.start();

        // Runnable with named thread
        Runnable r1 = new WorkerThreadTwo();
        Thread th = new Thread(r1, "RunnableThread");
        th.start();
        System.out.println("Runnable thread started -- " + th.getName());

        // WorkerThreadThree (Medium Priority)
        Runnable r2 = new WorkerThreadThree();
        Thread thread3 = new Thread(r2, "WorkerThreadThree");
        thread3.setPriority(Thread.NORM_PRIORITY);
        thread3.start();
    }
}
