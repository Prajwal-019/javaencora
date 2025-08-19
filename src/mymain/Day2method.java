package mymain;

public class Day2method {
     static int myFunc(int a,int b) {
         return a+b;    	 
     }
     //dot is used to add multiple parameter.
     static int calculating(int...numbers) {
    	 int sum=0;
    	 for(int i:numbers) {
    		 sum+=i;
    		 
    	 }
    	 return sum;
     }
	public static void main(String[] args) {
    System.out.println(calculating(4,5,6,1));
    
	}

}
