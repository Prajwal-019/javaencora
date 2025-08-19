package mymain;

public class Day7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
	    Thread.currentThread().setName("S main");
		System.out.println(Thread.currentThread().getName());
		
		
		System.out.println(Thread.currentThread().getId());
		System.out.println(Runtime.getRuntime().availableProcessors());
		
		System.out.println(Thread.currentThread().getState());
		

	}

}
