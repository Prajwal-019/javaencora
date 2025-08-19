package mymain;

public class Class {
	

	public static void main(String[] args) {
		

int a= Integer.parseInt(args[1]);
int b= Integer.parseInt(args[2]);
if(args[0].equals("add")) {
	System.out.println(a+b);
}
if(args[0].equals("sub")) {
	System.out.println(a-b);
}
if(args[0].equals("mul")) {
	System.out.println(a*b);
}
if(args[0].equals("div")) {
	System.out.println(a/b);
}



 




	}

}
