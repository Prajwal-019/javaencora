package mymain;

public class Day2c {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String day ="Monday";
		String myDay=switch(day) {
		case "Monday","Tuesday","Wednesday"->"WeekDay";
		case "Saturday","Sunday"->"WeekEnd";
		default->"NOT DEFINE";
		};
	    System.out.println(myDay);
		}

	}

