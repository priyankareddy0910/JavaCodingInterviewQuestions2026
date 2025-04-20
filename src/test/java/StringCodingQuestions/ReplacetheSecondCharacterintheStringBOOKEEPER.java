package StringCodingQuestions;

public class ReplacetheSecondCharacterintheStringBOOKEEPER {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s ="BOOKEEPER"; //BOOKE#PER
		
		StringBuilder newobj = new StringBuilder();
		
		char target='E';
		
		char replacement='#';
		
		int count =0;
		
		for(int i=0;i<s.length();i++) {
			
			char j=s.charAt(i); // bookeeper
			
			if(j==target){
				
				count++;
				
				
			if(count==2) {
				
				newobj.append(replacement);
				
			}else {
				
				newobj.append(j);
			}
		}else {
			
			newobj.append(j);
		}
		
		}
		
		System.out.println(newobj);
		
		
}
	
}