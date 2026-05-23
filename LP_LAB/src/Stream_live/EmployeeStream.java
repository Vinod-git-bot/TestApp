package Stream_live;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class EmployeeStream {
	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(new Employee(1, "vinod", 2000), new Employee(2, "Doug", 190000),
				new Employee(3, "Jack", 200000), new Employee(4, "Daisy", 240000));

		// Print the employee data using the stream
		employees.stream().forEach(emp -> System.out.println(emp));

		System.out.println("--------------------------------------------------");

		// Print the employee data by sorting employee salaries in descending order.
		List<Employee> sortBySalaryDesc = employees.stream().sorted((a, b) -> b.salary - a.salary)
				.collect(Collectors.toList());
		sortBySalaryDesc.stream().forEach(emp -> System.out.println(emp));

		System.out.println("--------------------------------------------------");

		// Filter the employee names starting with ‘J’
		List<Employee> startWithJ = employees.stream().filter(emp -> emp.name.startsWith("J"))
				.collect(Collectors.toList());
		startWithJ.stream().forEach(emp -> System.out.println(emp));

		System.out.println("--------------------------------------------------");

		// Return the employee object having max salary
		List<Employee> maxSal = employees.stream().sorted((a, b) -> (b.salary - a.salary)).limit(1)
				.collect(Collectors.toList());
		maxSal.stream().forEach(emp -> System.out.println(emp));

		System.out.println("--------------------------------------------------");

		Employee emp = employees.stream().reduce((a, b) -> a.salary > b.salary ? a : b).get();
		System.out.println("Max Sal: " + emp);

		System.out.println("--------------------------------------------------");

		Optional<Employee> empA = employees.stream().filter(empQ -> empQ.getId() == 2).findFirst();
		System.out.println("ID : " + empA.get().getId());

		System.out.println("--------------------------------------------------");

		// Return the employee object having nth highest salary example= 3rd highest
		Employee thirdMax = employees.stream().sorted((a, b) -> b.salary - a.salary).limit(3).skip(3 - 1).findFirst()
				.get();
		System.out.println("ID : " + thirdMax);

		//

		List<Integer> lk = List.of(1, 2, 5, 6, 8, 94, 1, 4, 8);
		int k = 2;
		Map<Integer, Long> hMap = lk.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		hMap.entrySet().stream().sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).limit(2)
				.forEach(tMap -> System.out.println(tMap.getKey() + " -> " + tMap.getValue()));

	}
}
