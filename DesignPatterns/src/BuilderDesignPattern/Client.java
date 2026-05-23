package BuilderDesignPattern;

public class Client {
	public static void main(String[] args) {
		Director director = new Director(new EngineeringStudentBuilder());
		Director director2 = new Director(new MbaStudentBuilder());

		Student engineerStudent = director.createStudent();
		Student mbaStudent = director2.createStudent();

		System.out.println(engineerStudent.toString());
		System.out.println(mbaStudent.toString());

	}
}
