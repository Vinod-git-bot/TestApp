package PrototypePattern;

public class Client {
	public static void main(String[] args) {
		Student obj = new Student(10, 50, "Vinod");
		Student obj1 = obj.clone();
		obj1.name = "Ganesh";

		System.out.println(obj.name);
		System.out.println(obj1.name);

	}
}
