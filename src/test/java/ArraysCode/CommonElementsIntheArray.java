package ArraysCode;

import java.util.ArrayList;
import java.util.HashSet;

public class CommonElementsIntheArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] a= {1,2,3,4,5};
		
		int [] b= {1,8,3,9,8,9,10};
		
		
		HashSet newobj = new HashSet();
		
		for(int k:a) {
			
			newobj.add(k);
			
			
		}
		
		HashSet newobj1 = new HashSet();
		
              for(int j:b) {
			
			if(newobj.contains(j)) {
				
				newobj1.add(j);
				
			}
			
			
		}
              
              System.out.println(newobj1);
		
		//3rd type
              
             /* int [] a= {1,2,3};
      		
      		int [] b= {2,8,3};
      		
      		ArrayList  unique=new ArrayList();
      		
      		
      		for(int i=0;i<a.length;i++) {
      			
      			for(int j=0;j<b.length;j++) {
      				
      				if(a[i]==b[j]) {
      					
      					unique.add(a[i]);
      					
      					
      				}
      				
      				
      			
      				
      			}
      			
      			
      			
      		}
      		
      		
      		System.out.println(unique);
		
		
		
		//2nd type:
		
		/*int [] b= {1,8,3,9,8,9,10};
		
		for(int i=0;i<a.length;i++) {
			
			for(int j=0;j<b.length;j++) {
				
				if(a[i]==b[j]) {
					
					System.out.println(a[i]);
					
					
				}
				
			}
			
			
		*/}

	}


