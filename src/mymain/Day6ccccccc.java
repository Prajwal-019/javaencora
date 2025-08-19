package mymain;

import java.util.HashMap;
import java.util.Map;

public class Day6ccccccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<Integer,String>myMap =new HashMap<Integer,String>();
		
		
		myMap.put(1, "ravi");
		myMap.put(2, "vi");
		myMap.put(3, "avi");
		myMap.put(4, "i");
		
		for(Map.Entry<Integer,String>entry :myMap.entrySet()) {
			System.out.println("key is"+ entry.getKey() +" value is "+ entry.getValue());
					
					var  value =myMap.get(2);
		}
		

	}

}
