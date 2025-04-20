package ArraysCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ReverseTheArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
     ArrayList<Integer> newobj = new ArrayList(Arrays.asList(10,9,8));
     
     int i=0, j=newobj.size()-1, temp;
     
     while(i<j) {
    	 
    	 temp=newobj.get(i);
    	 
    	 newobj.set(i, newobj.get(j));
    	 
    	 newobj.set(j, temp);
    	 
    	 
    	 i++;
    	 
    	 j--;
    	 
    	 
    	 
    	
    	 
    	 
     }
     
     
     System.out.println(newobj);
     
     
       
       



	}

}
