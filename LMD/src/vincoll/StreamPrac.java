package vincoll;

public class StreamPrac {
	public static void main(String[] args) {
		String st="Welcome to java";
		String[] sp=st.split(" ");
		
		String ans="";
		for(int i=sp.length-1; i>=0 ;i--) {
			ans+=sp[i]+" ";
		}
		System.out.println(ans);
	}
}
