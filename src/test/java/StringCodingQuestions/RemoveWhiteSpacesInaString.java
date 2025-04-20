package StringCodingQuestions;

public class RemoveWhiteSpacesInaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java Automation";
		
		// if you want remove left and right spaces then use trim method
		
		//replaceall("\\s","");
		
		//Without using inbuiltfunction
		
		String whitespaces="";
		
		for(int i=0;i<s.length();i++) {
			
			if(s.charAt(i)!=' ' && s.charAt(i)!='\t') {
				
				whitespaces=whitespaces+s.charAt(i);
				
			}
			
		}
		
		
		System.out.println(whitespaces);

	}

}
