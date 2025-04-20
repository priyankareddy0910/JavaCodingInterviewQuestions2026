package StringCodingQuestions;

import java.util.HashMap;

public class Printaabbbc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s="a2b3c1";
	
		for(int i=0;i<s.length();i++) {
			
			if(Character.isAlphabetic(s.charAt(i))) {
				
				System.out.print(s.charAt(i)); //a
				
			}else {
				
				//Character.isDigit(s.charAt(i));
				
				int x = Character.getNumericValue(s.charAt(i)); //2
				
				for(int j=1;j<x;j++) {//j<3 ,1,2
					
					System.out.print(s.charAt(i-1));
					
					
				}
			}
			
			
		}
	}
	
	
	

}
