package ArraysCode;

import java.util.Arrays;

public class ReverseAarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String a="i love java";
	      
	     String [] s= a.split(" ");
	     
	     String rev="";
	      
	      for(String k:s){
	          
	          if(!k.equalsIgnoreCase("java")){
	              
	        
	          for(int i=k.length()-1;i>=0;i--){
	              
	              rev=rev+k.charAt(i);
	                  
	          }
	          	          
	      }else {
	    	  rev=rev+k;
	      }
	      
	    
	     rev=rev+" ";
	}
	      
	     System.out.println(rev);

	}
	}