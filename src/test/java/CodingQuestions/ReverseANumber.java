package CodingQuestions;

public class ReverseANumber {

    public static void main(String[] args) {

        int num = 123;

        String stringNum = Integer.toString(num);
        String stringRevnum="";
        for(int i= stringNum.length()-1;i>=0;i-- ){
            stringRevnum = stringRevnum+ stringNum.charAt(i);
        }

        System.out.println("ReverseNumber is "+Integer.parseInt("stringRevnum"));



    }
}
