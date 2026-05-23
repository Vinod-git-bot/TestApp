package Practice;

import java.util.List;
import java.util.stream.Collectors;

class Employee {
	String name;
	String dep;
	double sal;

	public Employee(String name, String dep, double sal) {
		this.name = name;
		this.dep = dep;
		this.sal = sal;
	}

	public String getName() {
		return name;
	}

	public String getDep() {
		return dep;
	}

	public double getSal() {
		return sal;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDep(String dep) {
		this.dep = dep;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

}

public class StreamObj {
	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Alice", "it", 25.23), new Employee("bob", "hr", 28.23),
				new Employee("sachin", "exit", 125.23), new Employee("yuvi", "hr", 2566.23));

		System.out.println("Group element by department ");
		// Group element by department
		empList.stream().collect(Collectors.groupingBy(k -> k.getDep(), Collectors.counting())).entrySet().stream()
				.forEach(k -> System.out.println(k.getKey() + " " + k.getValue()));

		System.out.println("Highest Salary per Department ");
		// Highest Salary per Department
		empList.stream()
				.collect(Collectors.groupingBy(k -> k.getDep(),
						Collectors.maxBy((a, b) -> Double.compare(a.getSal(), b.getSal()))))
				.entrySet().stream()
				.forEach(k -> System.out.println(k.getValue().get().getDep() + " " + k.getValue().get().getSal()));

		System.out.println("Average Salary per Department ");
		// Average Salary per Department
		empList.stream().collect(Collectors.groupingBy(k -> k.getDep(), Collectors.averagingDouble(k -> k.getSal())))
				.entrySet().stream().forEach(k -> System.out.println(k.getKey() + " " + k.getValue()));

		System.out.println("Second Highest Salary ");
		// Second HIghest Salary
		empList.stream().sorted((a, b) -> Double.compare(b.getSal(), a.getSal())).limit(2).skip(1).findFirst()
				.ifPresent(k -> System.out.println(k.getName() + " " + k.getSal()));

		System.out.println("Filter + Get Names as List");
		// Filter + Get Names as List
		List<String> lsNameEmp = empList.stream().filter(k -> k.getDep().equals("hr")).map(k -> k.getName())
				.collect(Collectors.toList());
		System.out.println(lsNameEmp);

		System.out.println("Count Employee per Department");
		// Count Employee per Department
		empList.stream().collect(Collectors.groupingBy(k -> k.getDep(), Collectors.counting())).entrySet().stream()
				.forEach(k -> System.out.println(k.getKey() + " " + k.getValue()));

		System.out.println("Total Salary of all employee");
		// Total Salary of all employee
		double totalSal = empList.stream().mapToDouble(s -> s.getSal()).reduce((a, b) -> a + b).getAsDouble();
		System.out.println(totalSal);
	}
}
