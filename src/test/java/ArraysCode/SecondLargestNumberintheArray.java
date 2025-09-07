package ArraysCode;

import java.util.Arrays;

public class SecondLargestNumberintheArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//int  a[]= {1,3,3,3}; //7,8,9
		
		int a[]= {1,2,3,4};

		
		if(a.length<2) {
			
			System.out.println("ivalid output");
			
			return;

		}
		Arrays.sort(a);
		
		//7,8,9   //3 3-1 =2 3-2 =1  6,8
		
		for(int i=a.length-2;i>=0;i--) {  //i=0
			
			if(a[i]!=a[a.length-1]) { //3!=3
				
				System.out.println("the second largest numver is "+a[i]);
				
				
			}else {
				
				System.out.println("there is no  second largest number");
			}

				
			
			
		}
		
		
			}
			
		}
		

	


