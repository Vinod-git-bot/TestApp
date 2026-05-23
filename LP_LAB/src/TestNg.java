import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.*;

class Transaction {
	String date;
	int amount;

	public Transaction(String date, int amount) {
		this.date = date;
		this.amount = amount;
	}
}

public class TestNg {
	public static void main(String[] args) {
		int[] arr = new int[] { 7, 7, 7, 9, 3, 6, 1 };
		Integer[] arrT = Arrays.stream(arr).boxed().toArray(Integer[]::new);

		Map<Integer, Long> kMap = Arrays.stream(arrT)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		kMap.entrySet().stream().sorted(Map.Entry.<Integer, Long>comparingByKey().reversed())
				.forEach(tMap -> System.out.println(tMap.getKey() + ":" + tMap.getValue()));

		System.out.println("*************************************");
		/*----------------------------------------------------------------------------------*/
		String s = "ababcbacadefegdehi  jhklij";
		Map<Character, Long> freq = s.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		freq.entrySet().forEach(tMap -> System.out.println(tMap.getKey() + ":" + tMap.getValue()));
		System.out.println("*************************************");
		/*----------------------------------------------------------------------------------*/
		List<Transaction> transactions = Arrays.asList(new Transaction("2022-01-01", 100),
				new Transaction("2022-01-01", 200),

				new Transaction("2022-01-02", 300), new Transaction("2022-01-02", 400),

				new Transaction("2022-01-03", 500));

		Map<String, Integer> hMap = transactions.stream()
				.collect(Collectors.groupingBy(t -> t.date, Collectors.summingInt(t -> t.amount)));

		hMap.entrySet().forEach(taMap -> System.out.println(taMap.getKey() + " : " + taMap.getValue()));
		System.out.println("*************************************");
		/*----------------------------------------------------------------------------------*/

		Integer[] arrN = { 7, 7, 7, 9, 3, 6, 1 };

		Map<Integer, Long> countMap = Arrays.stream(arrN)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		List<Integer> filteredList = Arrays.stream(arrN).filter((Integer num) -> countMap.get(num) == 1)
				.collect(Collectors.toList());

		System.out.println(filteredList);
	}
}
