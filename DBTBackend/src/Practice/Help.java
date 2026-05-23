package Practice;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Help {

	public static void main(String[] args) {
		// count character ignore space
		String str1 = "hello world java";
		Long ans1 = str1.chars().filter(s -> s != ' ').count();
		System.out.println(ans1);

		// Find duplicate character in string
		String str2 = "programming";
		str2.chars().mapToObj(s -> (char) s).collect(Collectors.groupingBy(s -> s, Collectors.counting())).entrySet()
				.stream().filter(k -> k.getValue() > 1)
				.forEach(s -> System.out.println(s.getKey() + " " + s.getValue()));

		// first non-repeated character
		String str3 = "swiss";
		Character res = str3.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(s -> s, () -> new LinkedHashMap<Character, Long>(),
						Collectors.counting()))
				.entrySet().stream().filter(k -> k.getValue() == 1).map(k -> k.getKey()).findFirst().orElse(null);

		System.out.println(res);

		// Reverse a string
		String str4 = "hello";
		String reversed = IntStream.rangeClosed(1, str4.length())
				.mapToObj(i -> String.valueOf(str4.charAt(str4.length() - i))).collect(Collectors.joining());

		System.out.println(reversed);

		// Filter name starting with A,sort,join
		String[] arr1 = new String[] { "Charlie", "Alice", "Bob", "Anna", "David" };

		String ftrans = Arrays.stream(arr1).filter(s -> s.startsWith("A")).sorted((a, b) -> a.compareTo(b))
				.collect(Collectors.joining(", "));
		System.out.println(ftrans);

		// find the longest string in the array
		String longestStr = Arrays.stream(arr1).max((a, b) -> Integer.compare(a.length(), b.length())).orElse(null);
		System.out.println("longestStr: " + longestStr);

		// Remove duplicates form string Array
		String[] arr2 = new String[] { "java", "python", "java", "net", "c++" };
		String[] ansArr = Arrays.stream(arr2).distinct().toArray(size -> new String[size]);
		System.out.println("Removeed duplicate : " + Arrays.toString(ansArr));

	}

}