package mymain;

class AgeException extends Exception{
	public AgeException(String msg) {
		super("This is to deal with age:"+msg);
	}
}

public class Day6 {

	static void validateAge(int Age)throws AgeException {
		if(Age<18)
		{
			throw new AgeException("not eligible to vote");
		}
		else {
			System.out.println("Eligible to vote");
		}
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			
			validateAge(11);
			
			
			String name =null;
			System.out.println(name.length());
			
			
        }
		catch(NullPointerException e) {
			System.out.println("Exception is: "+e);
			
		}
		try {
			var a =5;
		    var b =0;
		    var res =a/b;
	        System.out.println(res);

		}
		catch(ArithmeticException e) {
			System.out.println("Exception is: "+e);
		}
		catch (Exception e) {
		System.out.println("Exception is: "+e);
	    }
	    finally {
	    	System.out.println("finally getting executed");
	    }
		System.out.println("end of the program");
	}
}
   

