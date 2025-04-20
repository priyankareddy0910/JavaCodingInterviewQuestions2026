package CodingQuestions;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SkipOnekeyAndValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap <String, Integer>newobj = new HashMap<String, Integer>();
		
		newobj.put("hey", 10);
		
		newobj.put("do",35);
		
	
	
		
		for(Map.Entry<String, Integer> k:newobj.entrySet()) {
			
			if(!k.getKey().equals("do") && k.getValue()!=35) {// both conditions should satify 
				
				
				System.out.println(k.getKey()+" "+k.getValue());
			}
			
		}
		
		

	}

}
