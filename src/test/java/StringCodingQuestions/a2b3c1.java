
package StringCodingQuestions;

import static org.junit.Assert.assertArrayEquals;

import java.util.Arrays;
import java.util.HashMap;

public class a2b3c1 {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s ="aabbbc"; //a:2b:3c:1
		
		char [] a =s.toCharArray();	
		
		int count =1;
		
		HashMap<Character,Integer> newobj = new HashMap<Character,Integer>();
		
		for(int i=0;i<a.length;i++) {
			
			if(!newobj.containsKey(a[i])) {
				
				newobj.put(a[i], count);
				
				
			}else {
				newobj.put(a[i], newobj.get(a[i])+1);
				
			}
			
		}
		
		
		
for(Character k:newobj.keySet()) {
	
	System.out.println(k+" "+newobj.get(k));
			
			
			
		}
		

}
	

}


//package StringCodingQuestions;
//
//import static org.junit.Assert.assertArrayEquals;
//
//import java.util.Arrays;
//import java.util.HashMap;
//
//public class a2b3c1 {
//
//
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//		String s ="aabbbc";
//
//		char [] a =s.toCharArray();
//
//		int count =1;
//
//		HashMap<Character,Integer> newobj = new HashMap<Character,Integer>();
//
//		for(int i=0;i<a.length;i++) {
//
//			if(!newobj.containsKey(a[i])) {
//
//				newobj.put(a[i], count);
//
//
//			}else {
//				newobj.put(a[i], newobj.get(a[i])+1);
//
//			}
//
//		}
//
//
//
//for(Character k:newobj.keySet()) {
//
//	System.out.println(k+" "+newobj.get(k));
//
//
//
//		}
//
//
//}
//
//
//}

