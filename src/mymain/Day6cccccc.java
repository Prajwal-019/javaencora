package mymain;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Day6cccccc {
	record Student(String name, int id) {}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Using HashSet (removes duplicates, unordered)
        Set<Student> studentHashSet = new HashSet<>();

        studentHashSet.add(new Student("Alice", 1));
        studentHashSet.add(new Student("Bob", 2));
        studentHashSet.add(new Student("Alice", 1)); // Duplicate
        studentHashSet.add(new Student("Charlie", 3));

        System.out.println("Using HashSet (No duplicates, unordered):");
        for (Student s : studentHashSet) {
            System.out.println(s);
        }

        // Using TreeSet (removes duplicates, sorted by ID)
        Set<Student> studentTreeSet = new TreeSet<>(Comparator.comparingInt(Student::id));

        studentTreeSet.add(new Student("Alice", 1));
        studentTreeSet.add(new Student("Bob", 2));
        studentTreeSet.add(new Student("Alice", 1)); // Duplicate
        studentTreeSet.add(new Student("Charlie", 3));

        System.out.println("\nUsing TreeSet (No duplicates, sorted by ID):");
        for (Student s : studentTreeSet) {
            System.out.println(s);
		

	}

	}
}
