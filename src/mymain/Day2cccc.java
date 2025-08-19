package mymain;

import java.util.List;

public class Day2cccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=0;i<=10;i++)
		{
			System.out.println(i);
		}
		List<Integer>myList=List.of(4,5,6);
		for(Integer i:myList) {
			System.out.println(i);
		}
		myList.forEach(i ->{
			System.out.println("number is"+i);
		}
		
	);
	}

}
