package ArraysCode;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class DuplicatesinArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ArrayList list = new ArrayList();
		
		list.add("apple");
        list.add("orange");
        list.add("apple");
        list.add("banana");
        list.add("orange");
		list.add("orange");

        
       
       for(int i=0;i<list.size();i++) {
    	   
    	   for(int j=i+1;j<list.size();j++) {
    		  
    		   
    		   if(list.get(i)==list.get(j)) {
    			   
    			  
    			   list.remove(j);
    			   
    			   
    		   }
    		   
    	   }
    	   
    	   
    	   
    	   
    	   
       }
        
        
		
		
       System.out.println("List after removing duplicates: " + list);
		

	}

}
