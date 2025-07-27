package May14;

public class PrimeNumber {

    public static void main(String[] args) {

        int[] arrnum = {5,7,10,11,100};
        int counter =0;
        for (int num=2;num<=600;num++){
            int numberofFactor=0;
            for(int i=2; i<=num/2;i++){
                if(num%i==0){
                    numberofFactor++;
                }
            }
            if(numberofFactor==0) {
                System.out.print(num + " ");
                counter++;
            }
            if(counter == 100){
                break;
            }
        }

    }
}
