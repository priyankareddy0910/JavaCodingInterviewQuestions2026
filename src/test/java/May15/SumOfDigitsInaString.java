package May15;

public class SumOfDigitsInaString {
    public static void main(String[] args) {
     String str = "4ab2c18";
     int result = 0;
     for(char c : str.toCharArray()){
         if(Character.isDigit(c)){
             result = result + Character.getNumericValue(c);
         }
     }
        System.out.println(result);
        System.out.println("mohan".substring(1,3));
    }
}
