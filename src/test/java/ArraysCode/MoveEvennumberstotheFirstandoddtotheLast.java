package ArraysCode;

import java.util.Arrays;

public class MoveEvennumberstotheFirstandoddtotheLast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers = {10, 25, 30, 47, 50, 65, 80, 99}; // Sample array
        int[] result = new int[numbers.length]; // New array to store sorted numbers
        int index = 0;

        // First loop: Store even numbers first
        for (int num : numbers) {
            if (num % 2 == 0) { // If the number is even
                result[index] = num;
                index++; // Move index forward
            }
        }

        // Second loop: Store odd numbers next
        for (int num : numbers) {
            if (num % 2 != 0) { // If the number is odd
                result[index] = num;
                index++; // Move index forward
            }
        }

        // Copy the sorted values back to the original array
        System.arraycopy(result, 0, numbers, 0, numbers.length);

        System.out.println(Arrays.toString(numbers)); // Print the result
    }




}


