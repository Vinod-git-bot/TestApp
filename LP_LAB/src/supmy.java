
public class supmy {
	public static void main(String[] args) {
		int arr[]= {2,7,11,15};
		int i,j;
		int count=0;
		
		for(i=0;i<4;i++)
		{
		 for(j=i+1;j<4;j++) {
			 if((arr[i]+arr[j])==9) {
				count++;
			 }
		 }
		}
		
		System.out.println("The Sum Pair Is " + count);
	}
}
