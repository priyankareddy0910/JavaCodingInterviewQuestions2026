package StringCodingQuestions;

public class EachletterTwiceInaString {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String input = "Hello";
		 
		 char[] a =input.toCharArray();
		 
		 StringBuilder newobj = new StringBuilder();
		 
		 for(int i=0;i<a.length;i++) {
			 
			 if(a[i]!='l') {
			 
			 newobj.append(a[i]).append(a[i]);
			 
			 
		 }else {
			 
			 System.out.println(newobj.append(a[i]));
		 }
			 }
		 
		 System.out.println(newobj.toString());
		 
	    }
	}