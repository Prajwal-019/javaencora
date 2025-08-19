package mymain;


class MyThread extends Thread{
	private String name;
	public MyThread(String name) {
		this.name =name;
	}
	
	@Override
	public void run() {
		super.run();
		for(int i=0;i<=5;i++) {
			System.out.println("Thread"+name+" "+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
public class Day7cccc {
	public static void main(String[] args) {
		var t1 =new MyThread("Thread 1");
		var t2 =new MyThread("Thread 2");
		var t3 =new MyThread("Thread 3");
		t1.setDaemon(true);
		t1.start();
		   try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		t2.start();
		try {
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		t3.start();
		try {
			t3.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
