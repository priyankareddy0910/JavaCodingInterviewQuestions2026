package ArraysCode;

import java.util.Arrays;

public class SecondLargestNumberintheArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] a= {1,2,8,8};// 4-1 = 3;

		if(a.length<2) {
			System.out.println("Inavlid output");
			return;
			}
		
		Arrays.sort(a);
		
		for(int i=a.length-2;i>=0;i--) {  // i =3;i =2;i=1
			
			if(a[i]!=a[a.length-1]) {
				
				System.out.println("the second Largest number is "+a[i]);
				return;
			}	
			
		}
	
		System.out.println("theere is no  second Largest number");
	   
	
			}
			
		}
		

	


