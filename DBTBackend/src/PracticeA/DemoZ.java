package PracticeA;

import java.util.*;
import java.util.stream.Collectors;

class Student {
	int id;
	String name;
	Map<String, Integer> marksObtained;

	public Student(int id, String name, Map<String, Integer> marksObtained) {
		super();
		this.id = id;
		this.name = name;
		this.marksObtained = marksObtained;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Map<String, Integer> getMarksObtained() {
		return marksObtained;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setMarksObtained(Map<String, Integer> marksObtained) {
		this.marksObtained = marksObtained;
	}

	@Override
	public String toString() {
		return "Student{id=" + id + ", name='" + name + '\'' + ", marksObtained=" + marksObtained + '}';
	}

}

public class DemoZ {
	public static void main(String[] args) {
		List<Student> students = List.of(new Student(1, "Alice", Map.of("Math", 85, "Science", 90)),
				new Student(2, "Bob", Map.of("Math", 34, "English", 88)),
				new Student(3, "Charlie", Map.of("History", 92, "Geography", 80)),
				new Student(4, "Diana", Map.of("Math", 95, "Science", 89, "English", 93)),
				new Student(5, "Ethan", Map.of("Computer", 20, "Math", 98)));

		/**
		 * List of failed student's : A student is considered failed if they score below
		 * 35 marks in at least one subject.
		 **/

		List<Student> failedStudents = students.stream()
				.filter(stu -> stu.getMarksObtained().values().stream().anyMatch(k -> k < 35))
				.collect(Collectors.toList());

		System.out.println(failedStudents);

		/**
		 * 
		 * Stream methods using predicates: filter, anyMatch, allMatch, noneMatch,
		 * dropWhile, takeWhile.
		 */
	}
}
