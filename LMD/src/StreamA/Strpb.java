package StreamA;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Strpb {
	public static void main(String[] args) {
		List<List<String>> ls = Arrays.asList(Arrays.asList("i", "love", "gold"),
				Arrays.asList("silver", "is", "better", "than", "gold"));

		Stream<String> filteredStream = ls.stream().flatMap(
				(List<String> tl) -> tl.stream().map((String stk)->stk.toLowerCase())
		);
		
		List<String> filteredStreamList=filteredStream.collect(Collectors.toList());
		
		System.out.println(filteredStreamList);
	}

}
