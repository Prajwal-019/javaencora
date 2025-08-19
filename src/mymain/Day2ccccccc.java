package mymain;

import java.util.Scanner;

public class Day2ccccccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
	    System.out.println("Enter your name");
	    String name=scanner.nextLine();
	    
	    System.out.println("Enter your age");
	     int age =scanner.nextInt();
	     
	     Integer i=Integer.valueOf(age);
	     System.out.println(i.getClass().getSimpleName());
	     
	     System.out.println("name is"+name+"age is"+age); 
	     
	     System.out.printf("Name is%s and age is %d",name,age);
	     System.out.println();
	     String res = String.format("Name is %s and age is %d",name,age);
	     System.out.println(res);
	     
	     System.out.printf("%-10s,%15s","Name","Age");
	     System.out.println("-----------------------------");
	     System.out.printf("%-10s,%1d",name,age);
	     scanner.close();
	}

}


