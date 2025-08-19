package mymain;

class Tigerr {
	String name="abc";
	int age;
	static String city="new yo";
	
	static class Lion{
		void Playing() {
			System.out.println("Lion is from"+ city);
		}
	}
	void roaring() {
		System.out.println("Tiger is roaring");
	}
}



public class Day3cc {
	String name="abc";
	int age;
	static String city="new yo";
	
	static class Lion{
		void Playing() {
			System.out.println("Lion is from"+ city);
		}
	}
	void roaring() {
		System.out.println("Tiger is roaring");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Tigerr tigerr=new Tigerr();	
		Tigerr.Lion lion= tigerr.new Lion();
		lion.Playing();
		
		
		//static data can assess outer class.
		//Tigerr.Lion lion=new Tigerr .Lion();
		
	}

}
