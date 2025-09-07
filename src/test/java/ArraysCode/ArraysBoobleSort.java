package ArraysCode;

import java.util.Arrays;

public class ArraysBoobleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {4,2,3,1};

		for(int i=0;i<a.length-1;i++) {// number of passes     0<3   0,1,2         0th pass  1st pass 2nd pass 
			
			for(int j=0;j<a.length-1;j++) { // each pass the iteration
				
				int temp;

				if(a[j]>a[j+1]) { // 4>2   4>3  
					
					temp=a[j];//4
					
					a[j]=a[j+1];
					
					a[j+1]=temp;  // 2,4,3,1 //2,3,4,1 //2,3,1,4
					
					
				}

				}
			
			
		}
		for(int num:a) {
			
			System.out.println(num)
;			
			
		}
		

//second way 
		//1,2,3,4
		/*for(int i=0;i<a.length-1;i++) { // Number of passes  // i =3
			for(int j=0;j<a.length-1;j++) { //iteration in each pass
				if(a[j]>a[j+1]) {// we are comparing the adjacent elements
					int temp =a[j];  //4
					a[j]=a[j+1]; // 2
					a[j+1]=temp;//4
				}
			}
		}
		*/System.out.println(Arrays.toString(a));

	}
}
