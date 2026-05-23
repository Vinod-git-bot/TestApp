package BuilderDesignPattern;

import java.util.*;

public class Student {
	int rollNumber;
	int age;
	String name;
	String fatherName;
	String motherName;
	List<String> subjects;

	public Student(StudentBuilder builder) {
		this.rollNumber = builder.rollNumber;
		this.age = builder.age;
		this.name = builder.name;
		this.fatherName = builder.fatherName;
		this.motherName = builder.motherName;
		this.subjects = builder.subjects;
	}

	@Override
	public String toString() {
		return "" + " roll number: " + this.rollNumber + " age : " + this.age + " name: " + this.name + " father name: "
				+ this.fatherName + " mother name: " + this.motherName + " Student Subject: " + this.subjects.get(0)
				+ ", " + this.subjects.get(1) + ", " + this.subjects.get(2);
	}
}
