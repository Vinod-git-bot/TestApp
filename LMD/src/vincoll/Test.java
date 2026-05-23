package vincoll;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Node {
	int val;
	int bal;

	public Node(int a, int b) {
		this.val = a;
		this.bal = b;
	}
}

public class Test {
	public static void main(String[] args) {

		List<String> ls = Arrays.asList("vinod", "ganesh", "tak");
		int count = (int) ls.stream().filter((String str) -> str.length() > 3).count();
		List<String> strLs = ls.stream().filter((String str) -> str.charAt(0) == 'v').collect(Collectors.toList());

		List<String> strLs1 = ls.stream().map((String str) -> str.toUpperCase()).collect(Collectors.toList());

		System.out.println(count);
		System.out.println(strLs);
		System.out.println(strLs1);

		List<List<String>> msList = Arrays.asList(strLs, strLs1);

		List<String> st = msList.stream()
				.flatMap((List<String> lst) -> lst.stream().map((String sk) -> sk.toUpperCase()) )
				.collect(Collectors.toList());
		System.out.println(st);

		Integer[] ik = new Integer[] { 10, 20, 30, 30, 40, 50 };
		List<Integer> lk = Arrays.asList(ik).stream().distinct().collect(Collectors.toList());
		System.out.println(lk);

		List<Integer> lk1 = Arrays.asList(ik).stream().sorted((a, b) -> b - a).collect(Collectors.toList());
		System.out.println(lk1);

		List<Integer> hk = Arrays.asList(101, 20, 30, 30, 40, 50);
		Collections.sort(hk, (a, b) -> {
			return b - a;
		});

		System.out.println(hk);

		List<Node> hk1 = Arrays.asList(new Node(11, 12), new Node(45, 35), new Node(30, 40));
		Collections.sort(hk1, (a, b) -> {
			return a.bal - b.bal;
		});

		for (Node nd : hk1) {
			System.out.println(nd.val + ":" + nd.bal);
		}

		List<Integer> hk2 = Arrays.asList(101, 20, 30, 30, 40, 50);
		List<Integer> fg = hk2.stream().filter((Integer kk) -> kk % 2 == 0).peek((Integer jj) -> System.out.println(jj))
				.map((Integer dd) -> dd * -1).peek((Integer iy) -> System.out.println(iy)).collect(Collectors.toList());

		int[] arr = new int[] { 7, 9, 3, 6, 1 };
		int[] ans = Arrays.stream(arr).filter((int dh) -> dh > 5).peek((int hj) -> System.out.println(hj)).toArray();

		String[] arr1 = new String[] { "7", "9", "3", "6", "1" };
		int[] ans1 = Arrays.stream(arr1).mapToInt((String ktl) -> Integer.parseInt(ktl))
				.peek((int fug) -> System.out.println(fug)).toArray();

		String[] arr3 = new String[] { "70", "951", "31", "86", "9981" };
		Arrays.stream(arr3).filter((String sy) -> sy.length() > 2).forEach((String skl) -> System.out.println(skl));

		int[] arr6 = new int[] { 7, 9, 3, 6, 1 };
		int x = Arrays.stream(arr6).reduce((int a, int b) -> a + b).getAsInt();
		System.out.println(x);

		//HashMap
		int[] nums = new int[] { 7, 9, 3, 6, 1 };
		List<Integer> items = Arrays.asList(Arrays.stream(nums).boxed().toArray(Integer[]::new));

		Map<Integer, Long> hFreq = items.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		hFreq.forEach((k, v) -> System.out.println(k + "::" + v));
	}
}
