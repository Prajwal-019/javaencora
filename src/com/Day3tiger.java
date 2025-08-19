package com;

public class Day3tiger {
	String name="atiger";
	int age;
	
	void Animal(String country,int age){
		
	}
	
	public Day3tiger(int age2) {
		// TODO Auto-generated constructor stub
	}

	void roaring() {
		System.out.println("Tiger is roaring");
	}

}
class Cub extends Day3tiger
{
	Cub(int age){
		super(age);
	}
	String cubname="g";
	String city="pune";
	
	void playing() {
		System.out.println("cub is playing");
}
	
	@Override
	void roaring() {
		super.roaring();
			System.out.println("cub is roaring");
		}
	}

