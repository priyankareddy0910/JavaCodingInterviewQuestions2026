package StringCodingQuestions;

public class StringisPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s ="nitin";
		
		
		// you have to reverse the string // tochararray or chartat  -nitin
		
		//if nitin i equal to s // it is palindrome
		
		String reverse="";
		
		for(int i=s.length()-1;i>=0;i--) {
			
			
			reverse=reverse+s.charAt(i);
		}
		
		
		System.out.println(reverse);
		
	

	
if(reverse.equals(s)) {
	
	System.out.println("it is palindrome");
		
		
	}else {
		System.out.println("it is not palindrome");
		
	}

}
	
}
