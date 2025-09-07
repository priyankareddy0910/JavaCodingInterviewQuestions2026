package May14;

public class fibanacciCode {

    public static void main(String[] args) {
        int n1=0;
        int n2=1;
        System.out.print(n1+ " "+ n2+ " ");
        for(int i=1; i<=15; i++){
            System.out.print((n1+n2)+ " ");
            int temp=n1;
            n1=n2;
            n2=n1+temp;
        }

    }
}
