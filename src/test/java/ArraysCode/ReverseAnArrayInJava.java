package ArraysCode;

import java.util.Arrays;

public class ReverseAnArrayInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] a = {1,2,3}; // 3-1=2
		
		//3,2,1
	
		int j=a.length-1; int i=0; int temp; 
		
		while(i<j) { //true //0<2  1<1
			
			temp=a[i]; //1
			
			a[i]=a[j]; //3
			
			a[j]=temp; //1
			
			i++;
			j--;
			
			
		}
		
		System.out.println(Arrays.toString(a));
		
		

	}

}
