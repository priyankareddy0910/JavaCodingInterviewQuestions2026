package StringCodingQuestions;

public class SwapTwoStringsWthoutUsingThirdone {
	
	public static void main(String[] args) {
		
		
		        String a="Hello";
				String b="Java";
				
				a=a+b;
				
				//HelloJava;
				
				 b=a.substring(0,a.length()-b.length());
				 
				 System.out.println(b);
				 
				 a=a.substring(b.length());
				 
				 System.out.println(a);
				
				
		
		
		
		
		 
		 
		
		
		
		
		
		
		
	     

}
	
}
