package May11;

public class ReverseWordsInSentence {

    public static void main(String[] args) {
        //input - "Hello World Program"
        //output -"olleH dlroW margorP"
        String str = "Hello World Program";
        String result = "";  // olleH
        String[] words = str.split(" ");
        for (String word : words) {
             String reverseWord= "";
            for(int i = word.length() - 1; i >= 0; i--) {
                reverseWord = reverseWord + word.charAt(i);
            }
            result = result+  reverseWord + " ";
        }
        System.out.println(result.trim());
    }
}
