package PracticeA;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DevpO {
	public static void main(String[] args) {
		// Majority Element II n/3

		int[] nums = { 3, 3, 3, -1, -1, -1, 2, 2, 2, 2, 2 };

		int mini = (nums.length / 3) + 1;

		List<Integer> res = Arrays.stream(nums).mapToObj(num -> (Integer) num)
				.collect(Collectors.groupingBy(num -> num, Collectors.counting())).entrySet().stream()
				.filter(k -> k.getValue() >= mini).map(k -> k.getKey()).collect(Collectors.toList());

		System.out.println(" Majority Element " + res);
	}
}
