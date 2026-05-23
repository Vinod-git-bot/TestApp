package BuilderDesignPattern;

public class Director {
	StudentBuilder builder;

	public Director(StudentBuilder builder) {
		this.builder = builder;
	}

	public Student createStudent() {
		if (builder instanceof EngineeringStudentBuilder) {
			return createEngineeringStudent();
		} else if (builder instanceof MbaStudentBuilder) {
			return createMbaStudent();
		}

		return null;
	}

	public Student createEngineeringStudent() {
		return builder.setAge(10).setFatherName("Vinod").setMotherName("Ranjan").setSubjects().build();
	}

	public Student createMbaStudent() {
		return builder.setAge(20).setFatherName("Tararam").setMotherName("Savita").setSubjects().build();
	}

}
