import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Snippet {
	public static void main(String[] args) {
		String sentence = "This is a sample sentence and this is a test sentence";
		Map<String, Long> hMap = Arrays.stream(sentence.split("\\s+"))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		hMap.forEach((word, count) -> System.out.println(word + ":" + count));

		Integer[] nums = new Integer[] { 7, 9, 3, 6, 1, 1 };
		Map<Integer, Long> iMap = Arrays.stream(nums)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		iMap.forEach((num, count) -> System.out.println(num + ":" + count));

		int[] arr = new int[] { 7, 7, 7, 9, 3, 6, 1 };
		Integer[] arrT = Arrays.stream(arr).boxed().toArray(Integer[]::new);

		Map<Integer, Long> kMap = Arrays.stream(arrT)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		kMap.forEach((num, count) -> System.out.println(num + ":" + count));

		long[] arr1 = new long[] { 7, 7, 7, 9, 3, 6, 1 };
		Long[] arrT1 = Arrays.stream(arr).boxed().toArray(Long[]::new);
	}
}