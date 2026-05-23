package StringStream;

import java.util.stream.*;

public class ReverseString {
	public static void main(String[] args) {
		String s = "the sky is blue";
		  String[] arr = s.split(" ");
	        int n = arr.length - 1;
	        String ans= IntStream.range(0, arr.length).filter(a -> arr[n - a].length() > 0)
	        		.mapToObj(a -> arr[n - a].trim())
	                .collect(Collectors.joining(" "));
	        System.out.println(ans);
	}
}
