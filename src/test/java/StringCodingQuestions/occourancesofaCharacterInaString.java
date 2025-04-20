package StringCodingQuestions;

import java.util.HashMap;
import java.util.HashSet;

public class occourancesofaCharacterInaString {
	

	 public static void main(String[] args) {
		
		 
		//String k ="priyanka";
		
		String j="success";
		
		char[] a = j.toCharArray();	 
		 HashMap<Character,Integer> newobj = new HashMap<Character,Integer>();
		 
		 // values vcan be duplicate keys should be unique
		 
		 int count =1;
		 for(int i=0;i<a.length;i++) {
			 
			 if(!newobj.containsKey(a[i])) {
				 
				 newobj.put(a[i],count);
				 
			 }else {
				 
				 newobj.put(a[i],newobj.get(a[i])+1);
			 }
			 
		 }
		 
		 for(Character i:newobj.keySet()) {
			 
			 if(newobj.get(i)>1) {
				 
				 System.out.println("the charcater duplicate is : "+i);
			 }
			 
	
			 
		 }
		 
		 
		 
		
	
				
				
			}
			
		}
		 
		 

