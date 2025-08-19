package mymain;


class User{
	String name="abc";
	int IFSC ;
	int  amount;
	
	
	User(int  amount){
		this.amount=amount;
		System.out.println("user is withdrawing  "+amount+"IFSC"+IFSC);
	}
	
	User(int id,int IFSC,String name){
		this(IFSC);
		System.out.println("user id is"+id);
	}
	
	void action() {
		System.out.println("user is withdrawing");
	}
}
	
	

public class Day3c {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User user =new User(33,101,"das");
		System.out.println(user.name);
	}

}
