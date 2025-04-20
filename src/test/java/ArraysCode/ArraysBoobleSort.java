package ArraysCode;

import java.util.Arrays;

public class ArraysBoobleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {4,2,3,1};
		
		
		
		//1,2,3,4
		
		for(int i=0;i<a.length-1;i++) { // Number of passes  // i =3
			
			for(int j=0;j<a.length-1;j++) { //iteration in each pass
				
				if(a[j]>a[j+1]) {// we are comparing the adjacent elements  
					
					   
					int temp =a[j];  //4
					
					a[j]=a[j+1]; // 2
					
					a[j+1]=temp;//4
					
				}
				
				
			}
			
			
		}
		
		System.out.println(Arrays.toString(a));
		

	}

}
