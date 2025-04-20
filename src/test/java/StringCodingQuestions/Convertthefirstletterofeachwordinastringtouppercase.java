package StringCodingQuestions;

public class Convertthefirstletterofeachwordinastringtouppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
   String s="quality assurance automation testing";
   
   StringBuilder result = new StringBuilder();
   
  String [] a = s.split(" ");
  
  for(String word:a) {
	  
	  if(word.length()>1) {
		  
		  result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
		  
		  
	  }
	  
	  
  }
  
  System.out.println(result.toString().trim());
   
   
   
   
	


	}

}
