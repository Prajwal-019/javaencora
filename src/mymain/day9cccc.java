package mymain;

import java.util.stream.IntStream;

@FunctionalInterface
interface Myfunctionalinterfacee {
	void Mymethod();
}

@FunctionalInterface
interface CalculationInterfacee {
	int calculating(int a, int b);
}

public class day9cccc {

	public static void main(String[] args) {

		// Original interface usage
		Myfunctionalinterfacee myFunInterface = new Myfunctionalinterfacee() {
			public void Mymethod() {
				System.out.println("Functional interface Normal Method");
			}
		};

		Myfunctionalinterfacee lambdaFun = () -> System.out.println("LAMBDA FUNCTION");

		myFunInterface.Mymethod();
		lambdaFun.Mymethod();

		CalculationInterface adding = (a, b) -> a + b;
		System.out.println("Sum using CalculationInterface: " + adding.calculating(4, 5));



		int result = IntStream.rangeClosed(1, 1000)
				.filter(day9cccc :: isPrime)      
				.map(n -> (n + 1) / 2)                     
				.sum();                                     

		System.out.println("Final Result (Sum of processed primes): " + result);
	}

	// Prime checking method
	public static boolean isPrime(int number) {
		if (number <= 1) return false;
		if (number == 2) return true;
		if (number % 2 == 0) return false;
		for (int i = 3; i <= Math.sqrt(number); i += 2) {
			if (number % i == 0) return false;
		}
		return true;
	}
}
