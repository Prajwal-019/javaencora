package mymain;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class day9c {

	public static void main(String[] args) {

		
		IntStream intStream = IntStream.range(1, 100);
		intStream.forEach(System.out::println);
		
		//-----------------------------------------------------------
		
		var streamOfStrings = Stream.generate(() -> "items").limit(10);
		streamOfStrings.forEach(System.out::println);
		
		//--------------------------------------------------------
		
		AtomicInteger counter = new AtomicInteger(1);
		
		var streamOfStrings1 = Stream.generate(() -> "items - " + counter.getAndIncrement()).limit(10);
		streamOfStrings1.forEach(System.out::println);

	}

}
