import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Transaction {
	String name;
	String gender;
	int amount;

	public Transaction(String name, String gender, int amount) {
		super();
		this.name = name;
		this.gender = gender;
		this.amount = amount;
	}

}

public class TranStream {
	public static void main(String[] args) {
		List<Transaction> tranList = List.of(new Transaction("Vinod", "male", 100),
				new Transaction("Ranjan", "female", 100), new Transaction("Savita", "female", 100),
				new Transaction("Kashvi", "female", 100), new Transaction("Ganesh", "male", 100),
				new Transaction("Kashvi", "female", 800), new Transaction("Ganesh", "male", 800)

		);

		// Female with thier transaction total amount
		Map<String, Integer> femaleAmtTot = tranList.stream().filter(t -> t.gender.equals("female"))
				.collect(Collectors.groupingBy(t -> (String) t.name, Collectors.summingInt(t -> t.amount)));

		System.out.println(femaleAmtTot);

		// count of Female having amount greater than 100
		Long amtFemaleCount = femaleAmtTot.entrySet().stream().filter(t -> t.getValue() > 100).count();
		System.out.println(" Amount Female Count: " + amtFemaleCount);

		// List of Female having amount greater than 100
		List<String> femaleList = femaleAmtTot.entrySet().stream()
				.filter(t -> t.getValue() > 100)
				.map(t -> t.getKey())
				.collect(Collectors.toList());
		System.out.println("Female Name having amount greater than 100: " + femaleList);
	
		
	}
}
