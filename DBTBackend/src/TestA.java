public class TestA {
	public static void main(String[] args) {
		String str1="vitnod";
		String str2="inoa";
		
		int i=0;
		int j=0;
		boolean flag=false;
		while(i<str1.length()) {
			while(i<str1.length() && j<str2.length() &&
					str1.charAt(i)==str2.charAt(j)) {
				i++;
				j++;
			}
			if(j==str2.length()) {
				flag=true;
				break;
			}
			i++;
		}
		System.out.println(flag);
		
	}
}
