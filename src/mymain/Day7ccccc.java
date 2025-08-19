package mymain;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class MyThread1 extends Thread{
	private String name;
	public MyThread1(String name) {
		this.name =name;
	}
	
	@Override
	public void run() {
		super.run();
		for(int i=0;i<=5;i++) {
			System.out.println(Thread.currentThread().getName()+" --"+name+" "+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	@Override
	protected void finalize() throws Throwable{
		super.finalize();
		System.out.println("Data is cleared");
	}
}
public class Day7ccccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		var t1 =new MyThread1("Thread 1");
		ExecutorService executor =Executors.newFixedThreadPool(2);
		System.out.println("submitting the task..");
		
		for(int i=1;i<=5;i++)
		{
			executor.submit(new MyThread1("Task"+i));
		}
		System.out.println(" all task submitted");
		executor.close();

		
		
		var t2= new MyThread1("Thread2");
		t2=null;
		
		System.gc();
		System.out.println("Data is cleared");
		
	}

}
