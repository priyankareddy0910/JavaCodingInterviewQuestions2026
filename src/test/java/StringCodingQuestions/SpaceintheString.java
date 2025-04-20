package StringCodingQuestions;

public class SpaceintheString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "--My--Name--------Is-----------XYZ------X--Y";
		
		String temp = "";
		
		//Method 1
		for(;;) {
			if(s.contains("--"))
			s=s.replaceAll("--","-");
//			s=s.replaceAll("--","-");
//			s=s.replaceAll("--","-");
			else
				break;
		}
		
		System.out.println(s);

	}
	
}
