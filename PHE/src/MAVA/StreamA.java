package MAVA;

import java.util.*;
import java.util.stream.Collectors;

class Student {

	private int id;
	private String name;
	private int roll;
	private List<String> subject;

	// Default Constructor
	public Student() {
	}

	// Parameterized Constructor
	public Student(int id, String name, int roll, List<String> subject) {
		this.id = id;
		this.name = name;
		this.roll = roll;
		this.subject = subject;
	}

	// Getter and Setter for id
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	// Getter and Setter for name
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	// Getter and Setter for roll
	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

	// Getter and Setter for subject
	public List<String> getSubject() {
		return subject;
	}

	public void setSubject(List<String> subject) {
		this.subject = subject;
	}

	// toString()
	@Override
	public String toString() {
		return "Student{" + "id=" + id + ", name='" + name + '\'' + ", roll=" + roll + ", subject=" + subject + '}';
	}
}

public class StreamA {
	public static void main(String[] args) {

		List<Student> students = Arrays.asList(new Student(1, "Vinod", 101, Arrays.asList("Java", "SQL")),
				new Student(2, "Amit", 102, Arrays.asList("Java", "Spring")),
				new Student(3, "Rahul", 109, Arrays.asList("Python", "SQL")),
				new Student(4, "Neha", 104, Arrays.asList("Java", "React")),
				new Student(5, "Pooja", 105, Arrays.asList("Angular")));

		// Filter students whose subject contains Java
		List<Student> st = students.stream().filter(s -> s.getSubject().contains("Java")).collect(Collectors.toList());
		System.out.println(st);

		// Find first student learning SQL
		Student sqStu = students.stream().filter(s -> s.getSubject().contains("SQL")).findFirst().orElse(null);
		System.out.println(sqStu);

		// Check if any student learning Python
		boolean br = students.stream().anyMatch(s -> s.getSubject().contains("Python"));
		System.out.println(br);

		// Check all students have minimum 2 subjects
		boolean sub2 = students.stream().allMatch(e -> e.getSubject().size() >= 2);
		System.out.println(sub2);

		// Get distinct subjects
		Set<String> distSub = students.stream().flatMap(s -> s.getSubject().stream()).collect(Collectors.toSet());
		System.out.println(distSub);

		// Count students learning Java
		long count = students.stream().filter(s -> s.getSubject().contains("Java")).count();
		System.out.println(count);

		// Sort students by name
		List<Student> stk = students.stream().sorted((a, b) -> a.getName().compareTo(b.getName()))
				.collect(Collectors.toList());
		System.out.println(stk);

		// Get student with max roll number
		Student maxRoll = students.stream().max((a, b) -> Integer.compare(a.getRoll(), b.getRoll())).get();
		System.out.println(maxRoll);

		// Group students by first subject
		Map<String, List<Student>> sp = students.stream().collect(Collectors.groupingBy(s -> s.getSubject().get(0)));
		System.out.println(sp);

		// Find duplicate subjects
		List<String> vk = students.stream().flatMap(s -> s.getSubject().stream())
				.collect(Collectors.groupingBy(sub -> sub, Collectors.counting())).entrySet().stream()
				.filter(e -> e.getValue() > 1).map(e -> e.getKey()).collect(Collectors.toList());

		System.out.println(vk);

		// Join all student names
		String res = students.stream().map(s -> s.getName()).collect(Collectors.joining(", "));
		System.out.println(res);
	}
}
