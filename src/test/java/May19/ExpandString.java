package May19;

public class ExpandString {

    public static void main(String[] args) {
        String s = "a2b3c1";
        String result = "";//aabbb

        for (int i = 0; i < s.length(); i =i+ 2) {
            char ch = s.charAt(i);
           // int count = s.charAt(i + 1) - '0';  // convert char digit to int
            int count = Character.getNumericValue(s.charAt(i + 1));

            for (int j = 0; j < count; j++) {
                result = result + ch;  // String concatenation
            }
        }

        System.out.println(result);
    }

}
