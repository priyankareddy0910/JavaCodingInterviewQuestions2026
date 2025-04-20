package ArraysCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CompareTwoHashMapsInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<String,Integer> newobj = new HashMap();
		
		newobj.put("a", 1);
		newobj.put("b", 2);
		newobj.put("c", 3);
		
	   HashMap<String,Integer> newobj1 = new HashMap();
		
	    newobj1.put("a", 1);
		newobj1.put("b", 2);
		newobj1.put("c", 3);
		
		
		//compare tow hashmaps
		
		newobj.equals(newobj1);
		
		//compare hashmaps for same keys
		
		newobj.keySet().equals(newobj1.keySet());
		
	    // findout the extra keys
		
		HashSet combine = new HashSet(newobj.keySet());
		
		combine.addAll(newobj1.keySet());
		
		combine.removeAll(newobj.keySet());
		
		
		System.out.println(combine);
		
		
		
		System.out.println(new ArrayList<>(newobj1.values()).equals(new ArrayList<>(newobj.values())));
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		

	}

}
