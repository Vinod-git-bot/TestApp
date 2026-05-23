package Practice;

import java.util.*;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Demo {
	public static void main(String[] args) {

		System.out.println("Printing Sum Of primitive num Long");
		// Printing Sum Of primitive num
		int num = 123456;
		long sum = String.valueOf(num).chars().map(s -> s - '0').reduce(0, (a, b) -> a + b);
		System.out.println(sum);

		System.out.println("Printing Sum Of primitive num Integer");
		Integer sumI = String.valueOf(num).chars().mapToObj(s -> Integer.valueOf(s) - '0').reduce((a, b) -> a + b)
				.get();
		System.out.println(sumI);

		System.out.println("Printing Anagrams List");
		// Anagrams
		String[] arr1 = new String[] { "vinod", "doniv", "ate", "eat", "tan", "nat" };
		List<List<String>> ans = new ArrayList<>(Arrays.stream(arr1).collect(Collectors.groupingBy(s -> {
			char[] sk = s.toCharArray();
			Arrays.sort(sk);
			return new String(sk);
		})).values()

		);

		System.out.println(ans);

		System.out.println("Frequency of each character in string ");
		// Frequency of each character in string
		String sy = "I love my india";
		Map<Character, Long> freq = sy.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(s -> s, Collectors.counting()));
		System.out.println(freq);

		System.out.println("Frequency of each Vovel ");
		// Frequency of each Vovel
		Map<Character, Long> vovFreq = sy.chars().filter(s -> s == 'a' || s == 'e' || s == 'i' || s == 'o' || s == 'u')
				.mapToObj(s -> (char) s).collect(Collectors.groupingBy(s -> s, Collectors.counting()));
		System.out.println(vovFreq);

		System.out.println("Comman Element between two array ");
		// Comman Element between two array
		int[] arr2 = new int[] { 1, 2, 3, 4 };
		int[] arr3 = new int[] { 3, 4 };

		Set<Integer> unique = IntStream.range(0, arr2.length).mapToObj(i -> (Integer) arr2[i])
				.collect(Collectors.toSet());

		List<Integer> ansj = Arrays.stream(arr3).filter(s -> unique.contains(s)).mapToObj(s -> (Integer) s)
				.collect(Collectors.toList());

		System.out.println(ansj);

	}
}
