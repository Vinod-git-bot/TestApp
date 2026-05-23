package PrototypePattern;

public class Student implements Prototype {
	int age;
	private int rollNumber;

	public Student(int age, int rollNumber, String name) {
		super();
		this.age = age;
		this.rollNumber = rollNumber;
		this.name = name;
	}

	String name;

	@Override
	public Student clone() {
		return new Student(this.age, this.rollNumber, this.name);
	}

}
