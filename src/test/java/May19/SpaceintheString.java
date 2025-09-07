package May19;

public class SpaceintheString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "--My--Name--------Is-----------XYZ------X--Y";

		for(;;){
			if(s.contains("--")){
				s = s.replaceAll("--","-");
			}else
				break;
		}

		System.out.println(s);

	}
	
}
