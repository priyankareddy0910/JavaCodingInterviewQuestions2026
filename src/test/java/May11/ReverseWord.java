package May11;

public class ReverseWord {

    public static void main(String[] args) {
        String str = "Mohan";
        String reversedString = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversedString = reversedString + str.charAt(i);
        }
        System.out.println("Reversed String: " + reversedString);

        String str2 = "Mohan";
        System.out.println(new StringBuilder(str2).reverse().toString());
    }
}
