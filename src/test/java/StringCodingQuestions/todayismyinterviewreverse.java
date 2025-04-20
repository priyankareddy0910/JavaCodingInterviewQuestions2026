package StringCodingQuestions;

public class todayismyinterviewreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String s = "todayismyinterview";

	        // Split the string into two parts (halfway split)
	        String firstPart = s.substring(0, s.length() / 2);
	        String secondPart = s.substring(s.length() / 2);

	        // Reverse each part
	        String reversedFirstPart = new StringBuilder(firstPart).reverse().toString();
	        String reversedSecondPart = new StringBuilder(secondPart).reverse().toString();

	        // Combine the reversed parts
	        String result = reversedFirstPart + reversedSecondPart;

	        System.out.println(result); // Output: "yadotsiymweivretni"
	    }
	

	}


