package StringCodingQuestions;

public class PartiallyReverseThestring {
	
	 public static void main(String[] args) {
	        String s = "priyanka";
	        String result = partialReverse(s, 3, 6);  // Reverse characters from index 2 to 5
	        System.out.println(result);  // 
	    }

	    public static String partialReverse(String s, int start, int end) {
	        // Extract the parts of the string
	        String part1 = s.substring(0, start);  // Before the part to reverse
	        System.out.println("part1"+part1);
	        String partToReverse = s.substring(start, end);  // Part to reverse
	        String part3 = s.substring(end);  // After the part to reverse

	        // Reverse the part using a loop
	        String reversedPart = "";
	        for (int i = partToReverse.length() - 1; i >= 0; i--) {
	            reversedPart += partToReverse.charAt(i);  // Append characters in reverse order
	        }

	        // Combine all parts and return the result
	        return part1 + reversedPart + part3;
	        
	    }
	}