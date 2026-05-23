package PracticeA;

import java.util.*;
import java.util.stream.Collectors;

public class Person {

	public static void main(String[] args) {

		System.out.println("Last Non-repeating Character in String");
		// Last Non-repeating Character in String
		String str = "Trege";
		Map<Character, Long> tMap = str.chars().mapToObj(t -> (char) t).collect(
				Collectors.groupingBy(t -> t, () -> new LinkedHashMap<Character, Long>(), Collectors.counting()));

		List<Character> ls = tMap.entrySet().stream().filter(t -> t.getValue() == 1).map(t -> t.getKey())
				.collect(Collectors.toList());

		System.out.println(ls.get(ls.size() - 1));
	}

}
