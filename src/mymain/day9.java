package mymain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class day9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		var list = Arrays.asList("cat", "dog", "rat", "done" , "run" , "play");
		
//		for(String name :list) {
//			if(name.contains("a"));
//			System.out.println(true);
//		}
		var res =list.stream().anyMatch(element -> element.contains("a"));
		System.out.println(res);
		
		var res1=list.stream().allMatch((element)-> {return element.contains("a");});
		System.out.println(res1);
		
		var filterdData = list.stream()
		
		.filter(element -> element.contains("a"))
		.collect(Collectors.toSet());
//		.forEach(e -> System.out.println(e));
		
		System.out.println(filterdData);
		System.out.println(filterdData.stream().count());
		
		//---------------------------------------
		
		filterdData.stream()
		.map(element -> element.toUpperCase())
		.forEach(System.out::println);
		
	   //------------------------------------------------------
		
		var numbers = List.of(4,6,8);
		var reduceRes = numbers.stream()
				.reduce(10,(sumRes,ele) -> sumRes +ele);
		System.out.println(reduceRes);

	}

}
