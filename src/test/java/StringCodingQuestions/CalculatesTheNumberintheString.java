package StringCodingQuestions;

public class CalculatesTheNumberintheString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s="Priyanka2b3n4";
		
		char[] a=s.toCharArray();
		
		int sum=0;
		
		for(int i=0;i<a.length;i++) {
			
			if(Character.isDigit(a[i])) {//boolean
				
				int k =Character.getNumericValue(a[i]);
				
				sum=sum+k;
				
				
			}
			
			
		}
		
		System.out.println(sum);
		
		
		
	
	}

}
