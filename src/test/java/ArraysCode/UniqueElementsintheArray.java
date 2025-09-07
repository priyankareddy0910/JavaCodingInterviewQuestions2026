package ArraysCode;

import java.util.Arrays;

public class UniqueElementsintheArray {
	
	public static void finduniqueElements(int []a){
	
for(int i=0;i<a.length;i++) {
		
		boolean isunique=false;
			for(int j=0;j<i;j++) {
					if(a[i]==a[j])	 { 			
				isunique=true;
				break;}
		}
		if(!isunique) {
			System.out.println(a[i]);
		}	
	}
	
	}
	public static void main(String[] args) {
		System.out.println("main  method");
		
		int a[]= {1,2,4,4,5}; //1,2,4,4	
		
		Arrays.sort(a);
		
		//for(int i=0;i<a.length-1;i++) {
			
			//if(a[i]!=a[i+1]) { //1!2 2!4 4!4
				
				//System.out.println(a[i]); 
						
				
			//}
			
			
		}
		
		
		
	
}
	

//}