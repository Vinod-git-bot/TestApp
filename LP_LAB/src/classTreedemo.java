import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern; 

public class classTreedemo {
	
	public static void main(String[] args) {
		
		String str="i love india";
		Pattern p=Pattern.compile("\\s");
		Pattern p1=Pattern.compile("[i]");
		String my[]=p.split(str);
		int MAX=0;
		
		Matcher m=p.matcher(str);
			for(String st:my) {
				
				Matcher mtr=p1.matcher(st);
				System.out.println(st);
				int count=0;
				while(mtr.find()) {
					System.out.println(mtr.start()+"--->"+ mtr.group());
					count++;
				}
				
				if(MAX<count) {
					MAX=count;
				}
			
				System.out.println();
			}
			System.out.println("MAX--->>"+MAX);
		}
}


