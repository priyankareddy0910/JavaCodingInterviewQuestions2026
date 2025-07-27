package May11;
import java.util.Arrays;
import java.util.Collections;
public class BubbleSort {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int arr[] = {4,2,3,1,100,200,900};
        for(int i=0; i<arr.length-1;i++){
            for(int j=0; j<arr.length-1-i;j++){
                if(arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        //using Arrays
        Integer arr1[] = {4,2,3,1,900};
        Arrays.sort(arr1, Collections.reverseOrder());
        System.out.println(Arrays.toString(arr1));
    }
}
