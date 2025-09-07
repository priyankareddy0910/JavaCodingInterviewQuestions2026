
package CodingQuestions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class RemovethesecondlargestNumberintheHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 HashMap<String, Integer> map = new HashMap<>();
	        map.put("Rajesh", 2000);
	        map.put("Akash", 3000);
	        map.put("Om", 4000);
	        map.put("Vijay", 2500);

	        // Step 1: Extract the entries and sort them by value in descending order
	        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());
	        entryList.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

	        // Step 2: Identify the second highest value
	        if (entryList.size() > 1) {
	            int secondHighestValue = entryList.get(1).getValue();

	            // Step 3: Remove the entry with the second highest value
	            Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
	            while (iterator.hasNext()) {
	                Map.Entry<String, Integer> entry = iterator.next();
	                if (entry.getValue().equals(secondHighestValue)) {
	                    iterator.remove();
	                    break;
	                }
	            }
	        }

	        // Print the updated HashMap
	        System.out.println("HashMap after removing the second highest element: " + map);
	    }
	

	}


