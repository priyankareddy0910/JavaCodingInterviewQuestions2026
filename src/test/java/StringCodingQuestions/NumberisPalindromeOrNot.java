package StringCodingQuestions;

import java.util.HashMap;
import java.util.HashSet;

public class NumberisPalindromeOrNot {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int num=16461;
		
		int rev=0;
		
		int orginalnumber=num;
		
		
		while(num!=0) {
			
			rev=rev*10+num%10;
					
			
			num=num/10;
			
		}
		
		System.out.println(rev);
		
		if(orginalnumber==rev) {
			
			System.out.println("it is palindrome number");
			
		}else {
			System.out.println("it is not palindrome");
		}
		
		
	}
	
}
	



