package ArraysCode;

import java.util.Arrays;

public class Movealloddnumberstothefrontandeven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1, 2, 3, 4, 5, 6, 7, 8}; // Input array
        moveOddsToFront(arr); // Function call
        System.out.println(Arrays.toString(arr)); // Print the modified array
    }

    public static void moveOddsToFront(int[] arr) {
        int indexOdd = 0; // Position to store odd numbers from the front
        int indexEven = arr.length - 1; // Position to store even numbers from the back

        // We use a single loop to process the entire array
        for (int i = 0; i <= indexEven; i++) {
            if (arr[i] % 2 != 0) {
                // If it's an odd number, place it at the `indexOdd` position
                arr[indexOdd] = arr[i];
                indexOdd++; // Move `indexOdd` forward
            } else {
                // If it's an even number, place it at the `indexEven` position
                arr[indexEven] = arr[i];
                indexEven--; // Move `indexEven` backward
            }
        }
    }
}