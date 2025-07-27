package May19;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemovetheDuplicatesCharactersFromString {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String  s="automation";
		StringBuilder result = new StringBuilder();
		for(char ch:s.toCharArray()) { //'a'  "a"
			
			if(result.indexOf(String.valueOf(ch))==-1) {
				
				result.append(ch);
			}

		}
		
		System.out.println(result.toString());
		Set<Character> uniqueCharacters = new LinkedHashSet<Character>();

		for(char c : s.toCharArray()){
			uniqueCharacters.add(c);
		}
        String result2="";
		for (char c: uniqueCharacters){
			result2 = result2 + c;
		}

		System.out.println(result2);
	}

}
