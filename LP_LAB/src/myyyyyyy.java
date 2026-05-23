
public class myyyyyyy {
	
	public static void main(String[] args) {
		String str="i lobe bjjn nnn aaaa";
		
		String my[]=str.split(" ");
		
		String str1="";
		
		for(int i=my.length-1;i>0;i--) {
			str1+=my[i]+".";
		}
		str1+=my[0];
		System.out.println(str1);
		
	}
}
