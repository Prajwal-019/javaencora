package mymain;

public class Day2cc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String day ="Monday";
		String myDay=switch(day) {
		case "Monday","Tuesday","Wednesday","Friday"->{
			System.out.println("its  aworking day");
			yield"WeekDay";
		}
		case "Saturday","Sunday"->{
			System.out.println("its a holiday");
			yield"weekend";
		}
		
		default->"NOT DEFINE";
		};
	    System.out.println(myDay);
		}

	}


