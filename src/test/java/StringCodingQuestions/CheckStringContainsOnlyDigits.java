package StringCodingQuestions;

public class CheckStringContainsOnlyDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="123a2";// string contains only alphabets
		
		boolean flag = true;
		
		//123a // 1-0 index 2- 1 index 3- 3 -index a- 4 th index
		
		for(char c:s.toCharArray()){  // returntype reference:array
			
			if(Character.isAlphabetic(c)) { //alphabets
				
				flag = false;
				
				
			}
			
			
		}if(flag==true) {
			
			System.out.println("String contains only alpha");
			
			
		}else {
			
			System.out.println("String contains non-alpha");
			
		}

	}

}
