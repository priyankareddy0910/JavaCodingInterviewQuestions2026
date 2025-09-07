package StringCodingQuestions;

public class HowtoReverseEachandEveryWordInaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java Coding questions";
		
		String [] a =s.split(" ");
		
		String rev="";
		
		for(String k:a) {	
			
			if(!k.equalsIgnoreCase("coding")) {
				
				for(int j=k.length()-1;j>=0;j--) {
					
					rev=rev+k.charAt(j);
					
				}}else {
					
					rev=rev+k;
				}
				
				rev=rev+" ";
				
			}
			
			
			
		System.out.println(rev);
		
		}
		
		
	}
	

	


