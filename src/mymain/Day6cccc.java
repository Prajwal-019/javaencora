package mymain;

import java.util.*;


class Student {
    String name;
    int[] marks = new int[3]; // marks[0] = Science, marks[1] = Social, marks[2] = Math

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Student: " + name);
        System.out.println("Science: " + marks[0]);
        System.out.println("Social: " + marks[1]);
        System.out.println("Math: " + marks[2]);
        System.out.println("-----------------------");
    }
}
public class Day6cccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<Student> studentList = new ArrayList<>();

	        // Add 5 students
	        studentList.add(new Student("Alice", new int[]{85, 78, 92}));
	        studentList.add(new Student("Bob", new int[]{76, 88, 90}));
	        studentList.add(new Student("Charlie", new int[]{90, 91, 93}));
	        studentList.add(new Student("David", new int[]{65, 70, 72}));
	        studentList.add(new Student("Eva", new int[]{88, 85, 87}));

	        // Display each student's marks
	        for (Student s : studentList) {
	            s.display();	  
		
	      
	        }
	}

}
