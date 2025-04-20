package StringCodingQuestions;

public class StringReverse {
	
public static void main(String[] args) {
	
	//1st way
	
	/*String s="prathyusha";
	
	char [] a = s.toCharArray();
	
	String reverse="";
	
	for(int i=a.length-1;i>=0;i--) {
		
		reverse=reverse+s.charAt(i);
		
	}
	
	*/
	//System.out.println(reverse);
	
	//2 nd process
	
	/*String s="prathyusha";
	
	String reverse ="";
	
   for(int i=s.length()-1;i>=0;i--) {
	   
	   reverse=reverse+s.charAt(i);   
			   
	   
   }
   
  */
	//System.out.println(reverse);
	
	String s ="priyanka";
	
	StringBuffer newobj = new StringBuffer(s);
	
	System.out.println(newobj.reverse());
	
	
	
		}



}
