package StringCodingQuestions;

public class  VowelsandConsanants {
	public static void main(String[] args) {
		
		String s="I have a language";
		
		//Iihavealanguage";
		
		int Vcount =0; //a,e,.i.o.u
		
		int count =0;
		
		int Cconst=0;
		
		String str=s.toLowerCase();
		
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)!=' '){
				
				count++;	
				}if(str.charAt(i)=='a' ||str.charAt(i)=='e' ||str.charAt(i)=='i' ||str.charAt(i)=='o' ||str.charAt(i)=='u') {
				Vcount++;
				
				
			}else if(str.charAt(i)>'a' && str.charAt(i)<='z'){
				
				Cconst++;
				
			}{
				
			}
		}
		
		System.out.println(Vcount);
		System.out.println(count);
		System.out.println(Cconst);
		
	}
}
