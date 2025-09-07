package ArraysCode;

import java.util.Arrays;

public class ArraySortedorNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a[] = {1,2,3}; // sorted  1,2,3  10,8,6
		
		boolean flag =true;
		
		for(int i=0;i<a.length-1;i++) {// i=0;i=1 i<3-1
			
			if(a[i]>a[i+1]) {  //18>12
				
				 flag = false; //
				
				
			}
			
		}
		
		if(flag==true) {
			
			System.out.println("sorted");
		}else {
			
			System.out.println("not sorted");
		}
	}

}
