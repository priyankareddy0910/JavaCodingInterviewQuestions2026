package ArraysCode;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

class DuplicatesintheArray {
	

	 public static void main(String[] args) {
		  
	 int [] a= {10,2,2,3}; // //2,5,10 
		
	 Set  newobj = new HashSet();
	 
	 for(int i=0;i<a.length-1;i++) {
		 
		 if(newobj.add(a[i])==false) {
			 
			 System.out.println(a[i]);
			 
		 }
		
		if(newobj.add(a[i])==false) {
			
			System.out.println(a[i]);
			
			
		}
		
		
	}
	
		 
	 }
	 
	
		 

		 
		
		
	}


//second way 
/** int [] a= {5,10,2,3,4,5,6,3};

for(int i=0;i<a.length;i++) {
	 
	 for(int j=i+1;j<a.length;j++) {
		 
		 if(a[i]==a[j]) {
			 
			System.out.println(a[j]);
			 
			 
		 }
		 
	 *///}
	 





