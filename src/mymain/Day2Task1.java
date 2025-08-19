package mymain;

import java.util.Scanner;

public class Day2Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		
        while(true)
		{
        	System.out.println("Tax Calculator");
    		System.out.println("----------------");
    		System.out.println("Enter the name");
    		String name=scanner.nextLine();
    		System.out.println("Enter the salary");
    		int Salary=scanner.nextInt();
    		String count="yes";
			if(Salary<=100)
			{
				System.out.println("Salary is"+"No Tax");
				
			}
			if(Salary>=500)
			{
				System.out.println("Salary is"+Salary+0.01);
			}
			if(Salary>=1000)
			{
				System.out.println("Salary is"+Salary+0.02);
			}
			System.out.println("do u need to continue");
			count=scanner.nextLine();
			if (count.equals("no"))
			{
				return;
			}
			scanner.nextLine();
		
        scanner.close();
		}
		

	}

}
