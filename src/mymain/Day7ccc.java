package mymain;

public class Day7ccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Thread downloadingThread = new Thread(()->{
			System.out.println("Downloading a file");
			for(int i=1;i<=10;i++) {
				try {
					Thread.sleep(1000);
					System.out.println("Downloading data ----"+i);
				}catch(InterruptedException e) {
					System.out.println("Downloading was interrupted");
				}
			}
		});
		downloadingThread.start();
		
		var buttonThread = new Thread(()-> {
			try {
				Thread.sleep(3000);
				downloadingThread.interrupt();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		
		}); 
		buttonThread.start();
	}

}
