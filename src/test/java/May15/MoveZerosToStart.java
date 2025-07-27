package May15;

import java.util.Arrays;

public class MoveZerosToStart {
    public static void main(String[] args) {
        int[] arr = {2, 3, 0, 5, 6, 0, 29, 0, 0,100};
        int[] result = new int[arr.length];
        int index = arr.length-1;

        for(int i=0; i<arr.length;i++){

            if(arr[i]!=0){
                result[index]=arr[i];
                index--;
            }
        }
        System.out.println(Arrays.toString(result));
    }
}