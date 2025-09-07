package May15;

import java.util.Arrays;

public class MoveNegativesLeft {
    public static void main(String[] args) {
        int[] arr = {12, -7, 5, -3, 9, -1, 4, -2};
        //{-2,-7,-3,-1,12,5,9,4}

        //left =0
        //right = 7


        int left = 0, right = arr.length - 1;

        while (left < right) {
            // If left is negative, move forward
            if (arr[left] < 0) {
                left++;
            }
            // If right is positive, move backward
            else if (arr[right] >= 0) { //-2>=0
                right--;
            }
            // Swap when left is positive and right is negative
            else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("Rearranged Array: " + Arrays.toString(arr));
    }


}
