package ArraysCode;

import java.util.ArrayList;
import java.util.HashMap;

public class ReverseArrayListStringsInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ArrayList<String> newobj1 = new ArrayList();
		HashMap<Integer,String> newobj = new HashMap();
		
		newobj.put(1,"Apple");
		
		newobj.put(2,"Mango");
		
		newobj.put(3,"chill");
		
	
		
		for(int i=newobj.size();i>=1;i--) {
			
			if(newobj.containsKey(i)) {
				
				newobj1.add(newobj.get(i));
				
				
			}
			
			
		}
		
		System.out.println(newobj1);
		
		
		
		
		

	}

}
