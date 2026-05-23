package MAVA;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class StreabB {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4};
		AtomicInteger sum = new AtomicInteger(0);
		
		int[] res = Arrays.stream(arr).map(i->sum.addAndGet(i))
				.toArray();
		System.out.println(Arrays.toString(res));
		
	}
}
