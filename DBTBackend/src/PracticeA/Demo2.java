package PracticeA;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Demo2 {

	public boolean canBeEqual(String s1, String s2) {
		Set<String> distStr = new HashSet<>();

		for (int i = 0; i < 2; i++) {
			char[] arr = s1.toCharArray();
			char temp = arr[i];
			arr[i] = arr[i + 2];
			arr[i + 2] = temp;
			distStr.add(new String(arr));
		}

		if (distStr.contains(s2)) {
			return true;
		}

		for (int i = 0; i < 2; i++) {
			char[] arr = s2.toCharArray();
			char temp = arr[i];
			arr[i] = arr[i + 2];
			arr[i + 2] = temp;
			if (distStr.contains(new String(arr))) {
				return true;
			}

		}

		return false;
	}

	public boolean streamCanBeEqual(String s1, String s2) {

		Set<String> distStr = IntStream.range(0, 2).mapToObj(i -> {
			char[] arr = s1.toCharArray();
			char temp = arr[i];
			arr[i] = arr[i + 2];
			arr[i + 2] = temp;
			return new String(arr);
		}).collect(Collectors.toSet());

		if (distStr.contains(s2)) {
			return true;
		}

		return IntStream.range(0, 2).mapToObj(i -> {
			char[] arr = s2.toCharArray();
			char temp = arr[i];
			arr[i] = arr[i + 2];
			arr[i + 2] = temp;
			return new String(arr);
		}).anyMatch(str -> distStr.contains(str));

	}

	public static void main(String[] args) {
		Demo2 d1 = new Demo2();

		// Check if Strings Can be Made Equal With Operations I
		String s1 = "abcd";
		String s2 = "cdab";
		System.out.println(d1.canBeEqual(s1, s2));

		// Using Stream
		System.out.println(d1.streamCanBeEqual(s1, s2));
	}
}
