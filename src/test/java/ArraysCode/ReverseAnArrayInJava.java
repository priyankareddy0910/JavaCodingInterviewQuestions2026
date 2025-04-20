package ArraysCode;

import java.util.Arrays;

public class ReverseAnArrayInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] a = {1,2,3};
		
		int i=0 , j=a.length-1, temp;
		
		
		while(i<j) {
			
			temp =a[i];
			
			a[i]=a[j];
			
			a[j]=temp;
			
			
			i++;
			
			j--;
			
				
			
		}
		
		System.out.println(Arrays.toString(a));
		
		

	}

}
