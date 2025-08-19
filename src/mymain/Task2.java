package mymain;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.Function;


public class Task2 {
	static int calculating(int us,int uk,BiFunction<Integer,Integer,Integer> myFunc) {
		return myFunc.apply(us,uk);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		while(true)
		{
        	System.out.println("tax paying");
    		System.out.println("----------------");
    		System.out.println("Enter the age");
    		int age=scanner.nextInt();
    		System.out.println("Enter the country");
    		String country=scanner.nextLine();
    		System.out.println("Enter the amount");
    		int amount=scanner.nextInt();
    		String count="yes";
    		if(age>=50)
			{
				System.out.println("us is"+amount+"0.01");
				System.out.println("uk is"+amount+"0.05");
				System.out.println("india is"+amount+"0.02");
			}
			System.out.println("do u need to continue");
			count=scanner.nextLine();
			if (count.equals("no"))
			{
				return;
			}
			scanner.nextLine();
		}
		
        
		
		
		

		 Function<Integer,Integer> age=amount->amount+1000;
	     System.out.println(age.apply(us,uk));
	     int res=calculating(us,uk,amount);
	     System.out.println("result is"+res);
	     
	}
}

