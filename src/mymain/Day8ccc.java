package mymain;

public class Day8ccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final Object L1 =new Object();
		final Object L2 =new Object();
		
		Thread  T1 =new Thread(()-> {
			synchronized(L1) {
				System.out.println("T1:Holding L1...");
				try {
					Thread.sleep(100);
				}catch (InterruptedException e1) {}
				System.out.println("T1: waiting for L2...");
				synchronized(L2) {
					System.out.println("T1:Holding L1 and L2");
			}
			
			}
		});
		Thread  T2 =new Thread(()-> {
			synchronized(L1) {
				System.out.println("T1:Holding L1...");
				try {
					Thread.sleep(100);
				}catch (InterruptedException e) {}
				System.out.println("T1: waiting for L2...");
				synchronized(L2) {
					System.out.println("T1:Holding L1 and L2");
			}
			
			}
		});
		T1.start();
		T2.start();
		

	}

}
