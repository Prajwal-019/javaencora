package mymain;

import java.util.HashSet;
import java.util.List;

public class Day6ccccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		var myList =List.of(4,5,6);
		
		var mySet =new HashSet<String>();
		mySet.add("Apple");
		mySet.add("grapes");
		mySet.add("mango");
		 
		
		System.out.println(mySet);
		
		
		var raviMarks = new StudentMarks1("ravi",1,2);
		var raviMarks1 = new StudentMarks1("ravi",1,2);
		
		System.out.println(raviMarks.equals(raviMarks1));
		System.out.println(raviMarks.name());
		System.out.println(raviMarks.toString());
		

	}

}
