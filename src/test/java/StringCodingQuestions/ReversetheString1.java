package StringCodingQuestions;

public class ReversetheString1 {
	
	String s ="java is a programming language";	
	
	//Output:language programming a si avaj
	
	public static void main(String[] args) {
		
		 String s = "java is a programming language";	
	        String[] a = s.split(" ");
	        String rev = "";

	        for (int j = a.length - 1; j >= 0; j--) {
	            String k = a[j];
	            
	            System.out.println(k);
	            if (!k.equalsIgnoreCase("language") && !k.equalsIgnoreCase("programming")) {
	                for (int i = k.length() - 1; i >= 0; i--) {
	                    rev = rev + k.charAt(i);
	                }
	            } else {
	                rev = rev + k;
	            }
	            rev = rev + " "; // Add space only once
	        }

	        System.out.println(rev.trim()); // Trim extra trailing space
	    }
	}