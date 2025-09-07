package ArraysCode;

import java.util.Arrays;

public class MergeTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int [] a= {1,2,3};
		
		int b[]= {4,5,6}; //1,2,3,4,5,6
		
		
		
		int [] combine = new int [a.length+b.length]; // 
		
		for(int i=0;i<a.length;i++) {
			
			combine[i]=a[i]; // 1 2 3         4 5 6
			/////               0 1 2         3 4 5
			
		}for(int j=0;j<b.length;j++) {
			
			combine[a.length+j]=b[j];
			

			
		}
		
		
			
			System.out.println(Arrays.toString(combine));
			
		
		

	}

}
