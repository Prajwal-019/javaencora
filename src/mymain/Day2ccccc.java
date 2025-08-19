package mymain;

import java.util.Scanner;

public class Day2ccccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner scanner=new Scanner(System.in);
    System.out.println("Enter your name");
    String name=scanner.nextLine();
    
    System.out.println("Enter your age");
     int age =scanner.nextInt();
     
     System.out.printf("Name is%s and age is %d",name,age);
     System.out.println();
     String res = String.format("Name is %s and age is %d",name,age);
     System.out.println(res);
    
     scanner.close();
	}

}
