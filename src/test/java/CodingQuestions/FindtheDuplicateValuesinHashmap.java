package CodingQuestions;

import java.util.HashMap;
import java.util.Map;

public class FindtheDuplicateValuesinHashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<String,Integer> newobj = new HashMap();
		
		newobj.put("pt", 1);
		newobj.put("pt1", 2);
		newobj.put("pt2", 2);
		newobj.put("pt3", 4);
		newobj.put("pt4", 4);
		newobj.put("pt5", 6);
		
		
	Integer [] a =newobj.values().toArray(new Integer[0]);
	
	HashMap<Integer,Integer> newobj1=new HashMap();
	
	int count =1;
	
	for(int i=0;i<a.length;i++) {
		
		
		
		if(!newobj1.containsKey(a[i])) {
			
			newobj1.put(a[i], count);
			
			
		}else {
			
			newobj1.put(a[i], count);
		}
		
		
	}
	
	
for(Map.Entry<Integer, Integer> entry:newobj1.entrySet()) {
		
		if(entry.getValue()>1) {
			
			System.out.println("duplicate values are"+entry.getValue());
			
			
		}
		
		
		
		
		

	}


}
}
