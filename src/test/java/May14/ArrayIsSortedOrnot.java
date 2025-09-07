package May14;

public class ArrayIsSortedOrnot {

    public static void main(String[] args) {
        int[] arrnum = {100,1,3,5,7};
        boolean flag = true;
        for(int i=0;i<arrnum.length-1;i++){
           if(arrnum[i]>arrnum[i+1]) {
               flag=false;
               break;
           }
        }
        if(flag)
            System.out.println("array is sorted");
        else
            System.out.println("array is not sorted");

    }
}
