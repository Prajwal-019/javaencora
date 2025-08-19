package mymain;

@FunctionalInterface
interface Myfunctionalinterfac{
	void Mymethod();
}

interface CalculationInterface{
	int calculating(int a,int b);
}
public class MYfunctioninterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Myfunctionalinterfac myFunInterface = new Myfunctionalinterfac() {
		
			public void Mymethod() {
				System.out.println("Functional interface Normal Method");
			}
		};
		
		Myfunctionalinterfac lambdaFun = () -> System.out.println("LAMBDA FUNCTION");
		
		myFunInterface.Mymethod();
		lambdaFun.Mymethod();
		
		CalculationInterface adding = (a,b) -> a + b;
		adding.calculating(4, 5);
		

	}

}
