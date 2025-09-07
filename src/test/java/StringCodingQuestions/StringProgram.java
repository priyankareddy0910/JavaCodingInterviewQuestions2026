package StringCodingQuestions;

public class StringProgram {

    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        String s4 = s3.intern();
        String s5 = new String("hello");

        System.out.println("s1 == s2: " + (s1 == s2));         // true
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true

        System.out.println("s1 == s3: " + (s1 == s3));         // false
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true

        System.out.println("s1 == s4: " + (s1 == s4));         // true
        System.out.println("s1.equals(s4): " + s1.equals(s4)); // true

        System.out.println("last output: " + (s1 == s5)); // false

        System.out.println("last output: " + (s1.equals(s5)));  //true
    }
}
