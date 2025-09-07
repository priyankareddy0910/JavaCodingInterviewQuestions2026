package StringCodingQuestions;

import java.util.ArrayList;
import java.util.List;

public class InAStringCharactersIntegersNumbers {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    String s="priyank@$a123";
		StringBuilder charac = new StringBuilder();
		StringBuilder special = new StringBuilder();
		StringBuilder newobj = new StringBuilder();
		for(int i=0;i<s.length();i++) {
			if(Character.isDigit(s.charAt(i))) {
				int num = Character.getNumericValue(s.charAt(i));
				newobj.append(num); //priyanka
				
				}else if(Character.isAlphabetic(s.charAt(i))) {
				charac.append(s.charAt(i));
			}else {
				special.append(s.charAt(i));
			}
		}
		// Convert StringBuilder to String variables
        String alphabeticChars = charac.toString();
        String specialChars = special.toString();
        String numericChars = newobj.toString();
        
       System.out.println(newobj);
		
		System.out.println(special);
		
		System.out.println(charac);
		
		
	
	}

}
