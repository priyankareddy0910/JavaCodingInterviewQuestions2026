package StringCodingQuestions;

public class CalculatesTheNumberintheS {

	public static void main(String[] args) {
		// TODO Auto-generated method stubs
		
		String s="23sdsdf 25sfs 24 wdsf";
		
		String  rev="";
		
		String p=s.replaceAll(" ", "");
		
		System.out.println(p);
		
		for(int i=0;i<s.length();i++) {
			
			if(s.charAt(i)!=' ') {
				
				rev=rev+s.charAt(i); //
			}
			
			
		}

		System.out.println("hey"+rev);
		
		String k=rev;
		
		int sum=0;
		
		for(int i=0;i<k.length();i++) {
			
			if(Character.isDigit(k.charAt(i))) {
				
				int j = Character.getNumericValue(k.charAt(i));//3
				
				sum=sum+j;
				
				
			}
			
			
		}
		
		System.out.println(sum);
		
		
	}

}





