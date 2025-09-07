package May15;

public class RemovingCharsSpeciNumberInString {

    public static void main(String[] args) {
        String str = "mohan1234^*^&^*&^&";
       String onlyAlphaBets = str.replaceAll("[^a-zA-Z]","");
        System.out.println(onlyAlphaBets);
        String str2 = "mohan1234^*^&^*&^&";
        String onlyNumber = str.replaceAll("[^0-9]","");
        System.out.println(onlyNumber);
        String str3 = "mohan1234^*^&^*&^&"; //1234^*^&^*&^&
        String removeallCharacter = str.replaceAll("[a-zA-Z]","");
        System.out.println(removeallCharacter);

        //Character.isDigit
        //Character.isAlphabet


    }
}
