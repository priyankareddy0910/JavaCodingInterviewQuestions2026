package StringCodingQuestions;

public class EvenIndexedCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="automation";
		
		System.out.println(s.length());
		
		for(int i=0;i<s.length();i++) {
			
			if(i%2==0) {
				
				System.out.println(s.charAt(i));
				
			}
			
		}

	}

}
