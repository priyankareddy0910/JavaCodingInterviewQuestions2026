package May11;
import java.util.Arrays;
public class ArrangeCharactersInAlphabeticalOrder {
    public static void main(String[] args) {
        //output - ahmno
        String str = "mohan";
        char[] charArray = str.toCharArray();  // {'m','o','h', 'a','n'}
        for(int i=0;i<charArray.length-1;i++) {
            for(int j=0;j<charArray.length-1-i;j++) {
                if(charArray[j]>charArray[j+1]) {
                    char temp = charArray[j];
                    charArray[j] = charArray[j+1];
                    charArray[j+1] = temp;
                }
            }
        }
        for(char c:charArray) {
            System.out.print(c);
        }

    }
}
