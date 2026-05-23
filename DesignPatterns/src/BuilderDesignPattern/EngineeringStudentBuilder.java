package BuilderDesignPattern;

import java.util.*;

public class EngineeringStudentBuilder extends StudentBuilder {

	@Override
	public StudentBuilder setSubjects() {
		List<String> sub = new ArrayList<>();
		sub.add("Data Structure");
		sub.add("Discreate Mathemathics");
		sub.add("Theory of computation");
		this.subjects = sub;
		return this;
	}

}
