package com;

public class Getterandsetters {
	

	    // Inner class: Person with getters and setters
	    static class Person {
	        // Private fields (encapsulation)
	        private String name;
	        private int age;

	        // Getter for name
	        public String getName() {
	            return name;
	        }

	        // Setter for name
	        public void setName(String name) {
	            this.name = name;
	        }

	        // Getter for age
	        public int getAge() {
	            return age;
	        }

	        // Setter for age
	        public void setAge(int age) {
	            this.age = age;
	        }
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person person = new Person();

        // Use setters to assign values
        person.setName("Alice");
        person.setAge(25);

        // Use getters to retrieve values
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
    }


	}


