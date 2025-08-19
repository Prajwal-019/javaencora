package mymain;


class Address{
	int doornumber;
	String stadd;
	String city;
	
	Address(int doornumber,String stadd,String city)
	{
		this.doornumber=doornumber;
		this.stadd=stadd;
		this.city=city;
	}
}


public class Day3s{
	int id;
	String name;
	Address address;
	
	public  Day3s (int id,String name, Address address)
	{
		this.id=id;
		this.name=name;
		this.address=address;
		
	}
	
	void printDetails() {
		System.out.println("name is"+name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Address add1= new Address(12,"brigade","pune");
		Day3s emp1=new Day3s(101,"Rav",add1);
		
		emp1.printDetails();
		

	}

}
