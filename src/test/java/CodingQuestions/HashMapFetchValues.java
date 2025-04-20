package CodingQuestions;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapFetchValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<String,String> newobj = new HashMap<String,String>();
		
		newobj.put("priyanka", "trainer");
		
		newobj.put("priyankaReddy", "hey");
		
		newobj.put("priyankas", "trainering");
		
		//3rd way
		
		Set s = newobj.entrySet();
		
		Iterator its =s.iterator();
		
		while(its.hasNext()) {
			
			Map.Entry<String, String> j = (Entry<String, String>) its.next();
					
					System.out.println(j.toString());
;			
			
		}
		
		
		
		
		//1st way 
		
		
		/*for(Map.Entry<String,String> entry : newobj.entrySet()){

            System.out.println(entry.getKey()+" "+entry.getValue());
          
            

        /*}

		
		
		//2nd way
		
		/*Set s = newobj.keySet();
		
		Iterator its =s.iterator();
		
		while(its.hasNext()) {
			
			String k= (String) its.next();	
			
			System.out.println(k+" "+newobj.get(k));
			
		*/}
		
		
		
		
		
		
		
		

	}


