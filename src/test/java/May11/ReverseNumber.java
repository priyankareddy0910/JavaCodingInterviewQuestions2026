package May11;

public class ReverseNumber {

    public static void main(String[] args) {

     int num= 121;
     int result =0;

     while(num>0){
         int digit = num%10;
         result = result*10+digit;
         num= num/10;
     }

        System.out.println(result);




    }
}
