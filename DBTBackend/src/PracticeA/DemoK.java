package PracticeA;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DemoK {
	public static void main(String[] args) {
		/**
		 * 
		 * Minimum Distance to the Target Element Input: nums = [1,2,3,4,5], target = 5,
		 * start = 3 Output: 1 Explanation: nums[4] = 5 is the only value equal to
		 * target, so the answer is abs(4 - 3) = 1.
		 **/
		
		
		int[] nums = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 };
		int target = 5;
		int start = 3;

		int minDistance = IntStream.range(0, nums.length).filter(ind -> nums[ind] == target)
				.map(ind -> Math.abs(ind - start)).min().orElse(0);
		System.out.println(minDistance);
	}
}
