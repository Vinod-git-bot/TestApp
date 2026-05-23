package vincoll;

import java.util.*;
import java.util.stream.Collectors;

class Student {
	String name;
	int roll;

	public Student(String name, int roll) {
		this.name = name;
		this.roll = roll;
	}
}

public class Testg {
	public static void main(String[] args) {
		List<Student> studentLs = new ArrayList<>();
		studentLs.add(new Student("Vinod", 10));
		studentLs.add(new Student("Rahul", 15));
		studentLs.add(new Student("Ganesh", 18));

		Map<String, Student> hMap = studentLs.stream().
				collect(Collectors.toMap(st -> st.name, st -> st));
		
		hMap.entrySet().
		forEach(tMap -> System.out.println(tMap.getKey() + tMap.getValue()));
	}
}
