package mymain;

class Tiger {
	String name="abc";
	int age;
	String city;
	
	// all about the constructor,this,constructor overloading.
	Tiger(String City){
		this.city=City;
		System.out.println("tiger is from "+city+"age is "+age);
	}
	
	
	Tiger(int age,int id,String city){
		this(city);
		System.out.println("Tiger id is "+id);
	}
	
	void roaring() {
		System.out.println("Tiger is roaring");
	}
}

public class Day3 {
	public static void main(String[] args) {
//		TODO Auto-generated method stub
//		Tiger tiger =new Tiger("Bangalore");
//		System.out.println(tiger.name);
		Tiger tiger =new Tiger(33,101,"das");
		System.out.println(tiger.name);
	}

	}
