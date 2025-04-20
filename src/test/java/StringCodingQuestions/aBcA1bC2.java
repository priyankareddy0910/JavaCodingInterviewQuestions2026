package StringCodingQuestions;

import java.util.Arrays;

public class aBcA1bC2 {

	//abcABC12

	public static void main(String[] args) {
		System.out.println(modifyString("aBcA1bC2"));
	}
	
	public static  String modifyString(String s) {
		System.out.println("given :"+s);
		StringBuilder lowercase = new StringBuilder();
		StringBuilder uppercase = new StringBuilder();
		StringBuilder digits = new StringBuilder();
		for(char c:s.toCharArray()) {
			
			
			if(Character.isLowerCase(c)) {
				
				lowercase.append(c);
				
			}else if (Character.isUpperCase(c)) {
				
				uppercase.append(c);
				
			}else if(Character.isDigit(c)) {
				
				digits.append(c);
				
			}
			
			
		}
		
		String Sortedlowercase =Sortstring(lowercase.toString());
		
		String Sorteduppercase =Sortstring(uppercase.toString());
		String Sorteddigit =Sortstring(digits.toString());
		
		return Sortedlowercase + Sorteduppercase + Sorteddigit;	
		
	}
	
	public static String Sortstring(String s) {
		
		char [] a =s.toCharArray();
		
		Arrays.sort(a);
		
		return new String(a);

	}

}
	