package StreamA;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.*;

public class Strp {
	public static void main(String[] args) {
		ArrayList<Integer> ls=new ArrayList<>();
		ls.add(10);
		ls.add(40);
		ls.add(50);
		ls.add(30);
		
		Long count=ls.stream().filter((Integer it)-> it >30).count();
		System.out.print(count);
		
		Stream<String> inputStream=Stream.of("ft","vinod"," ganesh","tak" ,"dhoni","kholi");
		
		Stream<String> filteredStream=inputStream.filter((String str) -> str.length()>2);
		
		List<String> filteredStreamList=filteredStream.collect(Collectors.toList());
		
		
		System.out.println(filteredStreamList);
	}
}
