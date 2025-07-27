package May19;
public class RearrangeString {
    public static void main(String[] args) {
        //String s =aBcA1bC2 output should be abcABC12
        String s = "aBcA1bC2";
        String lower = "";
        String upper = "";
        String digits = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLowerCase(ch)) {
                lower += ch;
            } else if (Character.isUpperCase(ch)) {
                upper += ch;
            } else if (Character.isDigit(ch)) {
                digits += ch;
            }
        }
        String result = lower + upper + digits;
        System.out.println(result);
    }
}
