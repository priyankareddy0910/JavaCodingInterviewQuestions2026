package StringCodingQuestions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;

class CountNumberOfWordsIntheString {
	
	
    public static void main(String [] args) {
    	
    	String s="Java Automation";
    	
    	int count =1;
    	 
    	for(int i=0;i<s.length();i++) {
    		
    		if(s.charAt(i)==' ' && s.charAt(i+1)!=' ') {
    			
    			count ++;
    			
    		}
    		
    	}
    	
    	System.out.println(count);
    	
    }
    
    
    
    
}

        
   
    

	
	
	
		

	





