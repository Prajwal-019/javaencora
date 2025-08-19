package mymain;

import java.util.stream.IntStream;

public class day9cc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = IntStream.range(1, 100000000).toArray();
		var startTime = System.currentTimeMillis();
		var ops = IntStream.of(numbers).sum();
		var stopTime = System.currentTimeMillis();
		System.out.println("time taken by NORMAL PROCESS --" + (stopTime - startTime) + "ms");
		
		
		
		var pstartTime = System.currentTimeMillis();
		var pops = IntStream.of(numbers).parallel().sum();
		var pstopTime = System.currentTimeMillis();
		System.out.println("time taken by PARALLEL PROCESS --" + (pstopTime - pstartTime) + "ms");


	}

}
