package Practice;

import java.util.Arrays;

public class DemoABV {
	public static void main(String[] args) {
		int [] arr ={45,3,9,1,12};
		
		int l=0;
		int r=arr.length-1;
		
		while(l<r) {
			if(arr[l]==0) {
				while(arr[r]==0) {
					r--;
				}
				int temp=arr[r];
				arr[r]=arr[l];
				arr[l]=temp;
				
			}else {
				l++;
			}
		}
		
	
		System.out.println(Arrays.toString(arr));
		
		
	}
}
