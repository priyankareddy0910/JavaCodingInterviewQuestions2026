package ArraysCode;

import java.util.ArrayList;

public class GivenArrayListSortedOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 ArrayList<String> list = new ArrayList<>();
	        list.add("bananana");
	        list.add("an");
	        list.add("cherry");

	       boolean flag=true;
	       
	       for(int i=0;i<list.size()-1;i++) {
	    	   
	    	   if(list.get(i).compareTo(list.get(i+1))>0) {
	    		   
	    		   flag=false;
	    		   
	    		   
	    	   }
	    	   
	    	   
	       }
	       
	       if(!flag) {
	    	   
	    	   System.out.println("not sorted");
	    	   
	       }else {
	    	   
	    	   System.out.println("sorted");
	       }
	} 

}
