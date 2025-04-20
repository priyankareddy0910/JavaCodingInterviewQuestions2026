package ArraysCode;

import java.util.Arrays;

public class ArraySortedorNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a[] = {1,2,3};
		
		boolean flag =true;
		
		for(int i=0;i<a.length-1;i++) {
			
			if(a[i]>a[i+1]) {
				
				 flag = false;
				
				
			}
			
		}
		
		if(flag==true) {
			
			System.out.println("sorted");
		}else {
			
			System.out.println("not sorted");
		}
	}

}
