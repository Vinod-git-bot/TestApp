package PracticeA;

import java.util.Arrays;
import java.util.stream.IntStream;



public class DemoA {
	public static void main(String[] args) {
		int[] arr1 = { 1, 2, 3, 4, 5 };
		int n = arr1.length;
		final int k = 13 % n;

		int[] arr2 = new int[n];

		for (int i = 0; i < n; i++) {
			arr2[(i + k) % n] = arr1[i];
		}
		System.out.println(Arrays.toString(arr2));

		// using stream
		int[] arr3 = IntStream.range(0, n).map(i -> arr1[(i - k + n) % n]).toArray();
		System.out.println(Arrays.toString(arr3));

	}
}
