package May19;

public class StringCompression {

    public static void main(String[] args) {
        String input = "aaabbbc";
        String output = ""; //a3

        int count =1;

        for(int i=0;i<input.length();i++){

            if(i+1<input.length() && input.charAt(i)==input.charAt(i+1)){
                count++;
            }else{
               output = output + input.charAt(i) +count;;
               count=1;
            }
        }

        System.out.println(output);

    }
}
