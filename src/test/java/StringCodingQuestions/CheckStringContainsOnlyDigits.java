package StringCodingQuestions;

public class CheckStringContainsOnlyDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="ab123";
		
		boolean flag = true;
		
		for(char c:s.toCharArray()){
			
			if(!Character.isDigit(c)) {
				
				flag = false;
				
				
			}
			
			
		}if(flag==true) {
			
			System.out.println("String contains only digits");
			
			
		}else {
			
			System.out.println("String contains non-digits");
			
		}

	}

}
