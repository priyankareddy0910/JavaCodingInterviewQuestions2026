package StringCodingQuestions;

public class RemovetheDuplicatesCharactersFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String  s="automation";
		
		StringBuilder result = new StringBuilder();
		
		for(char ch:s.toCharArray()) {
			
			if(result.indexOf(String.valueOf(ch))==-1) {
				
				result.append(ch);
				
			}
			
			
		}
		
		System.out.println(result.toString());
		
		
		
	}

}






















