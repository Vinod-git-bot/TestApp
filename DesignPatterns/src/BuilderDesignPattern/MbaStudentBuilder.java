package BuilderDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class MbaStudentBuilder extends StudentBuilder {
	@Override
	public StudentBuilder setSubjects() {
		List<String> sub = new ArrayList<>();
		sub.add("Finance");
		sub.add("It Prod Finance");
		sub.add("Data warehouse");
		this.subjects = sub;
		return this;
	}
}
