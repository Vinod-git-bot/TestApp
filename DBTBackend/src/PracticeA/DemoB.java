package PracticeA;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DemoB {
	public static void main(String[] args) {
		String s1 = "abe";
		String s2 = "bea";

		int n = s1.length();
		Set<String> uiqueStr = new HashSet<>();
		uiqueStr.add(s1);

		String s1E = "";
		String s1O = "";
		String s2E = "";
		String s2O = "";

		s1E = IntStream.range(0, n).filter(i -> i % 2 == 0).mapToObj(s -> String.valueOf(s1.charAt(s))).sorted()
				.collect(Collectors.joining());

		s1O = IntStream.range(0, n).filter(i -> i % 2 != 0).mapToObj(s -> String.valueOf(s1.charAt(s))).sorted()
				.collect(Collectors.joining());

		s2E = IntStream.range(0, n).filter(i -> i % 2 == 0).mapToObj(s -> String.valueOf(s2.charAt(s))).sorted()
				.collect(Collectors.joining());

		s2O = IntStream.range(0, n).filter(i -> i % 2 != 0).mapToObj(s -> String.valueOf(s2.charAt(s))).sorted()
				.collect(Collectors.joining());

		System.out.println(s1E.equals(s2E) && s1O.equals(s2O));
	}
}
