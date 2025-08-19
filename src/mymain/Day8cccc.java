package mymain;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
public class Day8cccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final Lock lock1 = new ReentrantLock();
        final Lock lock2 = new ReentrantLock();

        Thread T1 = new Thread(() -> {
            try {
                // Always lock lock1 then lock2 (fixed order)
                lock1.lock();
                System.out.println("T1: Holding lock1...");
                Thread.sleep(100);

                lock2.lock();
                System.out.println("T1: Holding lock1 and lock2");

            } catch (InterruptedException e) {
                e.printStackTrace();
            }finally {
                lock2.unlock();
                lock1.unlock();
            }
        });

        Thread T2 = new Thread(() -> {
            try {
                // Lock in same order: lock1 then lock2
                lock1.lock();
                System.out.println("T2: Holding lock1...");
                Thread.sleep(100);

                lock2.lock();
                System.out.println("T2: Holding lock1 and lock2");

            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock2.unlock();
                lock1.unlock();
            }
        });

        T1.start();
        T2.start();
    }

	}


