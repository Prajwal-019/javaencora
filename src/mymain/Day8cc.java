package mymain;


class Bank1 {
	static int balance=1000;
	
	synchronized static void transaction(String fromAcc,String toAcc,int amount) {
		System.out.printf("%d is transfered from %s account to %s account \n",amount,fromAcc, toAcc);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}


public class Day8cc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		var UserOne = new Thread(()->{ Bank1.transaction("sarika ","siri",1000);
		});
		var UserTwo = new Thread(()->{ Bank1.transaction("ram","sham",1000);
		});
		
		UserOne.start();
		UserTwo.start();
		

	}

}
