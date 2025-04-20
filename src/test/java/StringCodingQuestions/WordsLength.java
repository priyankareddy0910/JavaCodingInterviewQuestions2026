package StringCodingQuestions;

public class WordsLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        String s = "priyanka is doing good in interview";
		        
		        String[] words = s.split(" ");  // Split sentence into words
		        
		        String shortestWord = words[0];
		        String longestWord = words[0];

		        // Iterate over all words to find the shortest and longest
		        for (int i = 1; i < words.length; i++) {
		            if (words[i].length() < shortestWord.length()) {
		                shortestWord = words[i];  // Update shortest word
		            }
		            if (words[i].length() > longestWord.length()) {
		                longestWord = words[i];  // Update longest word
		            }
		        }

		        // Print the results
		        System.out.println("Shortest word: " + shortestWord + " (length: " + shortestWord.length() + ")");
		        System.out.println("Longest word: " + longestWord + " (length: " + longestWord.length() + ")");
		    }
		

	}


