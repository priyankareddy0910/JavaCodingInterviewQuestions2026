package StringCodingQuestions;

public class ConvertHELLOintoStringhello {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="HELLO";
		
		char [] a =s.toCharArray();
		
		String rev="";
		
		for(int i=0;i<a.length;i++) {
			
		rev=rev+Character.toLowerCase(a[i]);
			
			
		}
		
		System.out.println(rev);

	}

}
