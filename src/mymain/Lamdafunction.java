package mymain;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Lamdafunction {
	static int calculating(int a,int b,BiFunction<Integer,Integer,Integer> myFunc) {
		return myFunc.apply(a,b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//functional interface
		
	
			
		
     Function<Integer,Integer> square=x->x*x;
     System.out.println(square.apply(5));
     
     //for 2 parameter 
     
     BiFunction<Integer,Integer,Integer> add=(x,y)->x+y;
     System.out.println(add.apply(5,6));
     //for mpre parameter use lamda function(Higher order function
     int res=calculating(5,6,add);
     System.out.println("result is"+res);
     
	}

}

