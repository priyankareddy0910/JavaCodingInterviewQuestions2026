package May19;
public class InAStringCharactersIntegersNumbers {
    public static void main(String[] args) {
        String s = "Mohan@$a123";
        StringBuilder charac = new StringBuilder();
        StringBuilder special = new StringBuilder();
        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                int num = Character.getNumericValue(s.charAt(i));
                digits.append(num);
            } else if (Character.isAlphabetic(s.charAt(i))) {
                charac.append(s.charAt(i));
            } else {
                special.append(s.charAt(i));
            }
        }
        String alphabeticChars = charac.toString();
        String specialChars = special.toString();
        String numericChars = digits.toString();
        System.out.println(digits);
        System.out.println(special);
        System.out.println(charac);
    }

}
