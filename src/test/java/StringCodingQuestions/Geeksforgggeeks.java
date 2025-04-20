package StringCodingQuestions;

public class Geeksforgggeeks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="geekksforgggeeks";
		
		//ee,kk,ggg
		
		char[] a =s.toCharArray();
		
		String  k="";
		
		
		for(int i=0;i<a.length;i++) {
			
			char p = a[i];
			
			if(p=='e' || p=='k' || p=='g') {
				
		        k=k+a[i];
				
				
			}
			
			
			
			
			
		}
		
		System.out.println(k);
		
		
		
		

	}

}
