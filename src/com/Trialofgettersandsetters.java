package com;

public class Trialofgettersandsetters {
	static class dog{
		private int age;
		private String name;
		public int getAge() {
			return age;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	dog	dog=new dog();
	 dog.setName("Max");
     dog.setAge(5);

     
     System.out.println("Name: " + dog.getName());
     System.out.println("Age: " + dog.getAge());
 }


	


	}


