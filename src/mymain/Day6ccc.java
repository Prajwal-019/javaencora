package mymain;

import java.util.ArrayList;
import java.util.List;



class Box<T>{
	T myData;
	
	void setContent(T mydata) {
		this.myData =myData;
	}
	
	T getData(){
		return myData;
	}
}
public class Day6ccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      List<String> fruits =new ArrayList<String>();
       Object obj="abc";
       System.out.println(obj);
       System.out.println(obj.getClass().getName());
       
       String str=(String)obj;
       System.out.println(str.length());
       
      Box<Integer>num=new Box<Integer>();
      num.setContent(123);
      System.out.println(num.getData());
      
      
      Box myBox=new Box();
      myBox.setContent("hello");
      System.out.println(myBox.getData());
      
      var numbers=new ArrayList<Integer>();
      
      
      fruits.add("apple");
      fruits.add("mango");
      fruits.add("bannana");
      fruits.add("organge");
     
	
	for (String fruit:fruits) {
		System.out.println(fruit);
	}
	fruits.remove("apple");
	System.out.println(fruits);
}

}
