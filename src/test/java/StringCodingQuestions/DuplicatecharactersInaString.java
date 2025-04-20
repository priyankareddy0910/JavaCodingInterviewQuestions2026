package StringCodingQuestions;

import java.util.HashSet;
import java.util.Set;

public class DuplicatecharactersInaString {
	
	 public static void main(String[] args) {
		
		 
		 String s = "priyanka";
		 
		char[] a =  s.toCharArray();
		
		HashSet newobj = new HashSet();
		
		
		for(int i=0;i<a.length;i++) {
			
			if(newobj.add(a[i])==false) {
				
				System.out.println(newobj);
				
				
				
			}
			
		}
		 
		 
		 
			 }
	 
	 
	/**String s ="priyanka";
		
		char[] k  =s.toCharArray();
				
				char rev=' ';
	;		
			for(int i=0;i<k.length;i++) {
				
				for(int j=i+1;j<k.length;j++) {
					
					if(k[i]==k[j]) {
						
						rev=k[j];
						
						
					}
					
				}

				
			}
			
			System.out.println(rev);
		
			
			
			 
		 
	*/}

			 
			


