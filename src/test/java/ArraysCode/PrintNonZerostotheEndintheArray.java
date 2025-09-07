package ArraysCode;

import java.util.Arrays;

public class PrintNonZerostotheEndintheArray {
		
		 public static void main(String[] args) {
		        int[] arr = {1, 0, 7, 0, 4, 0, 5, 0}; // Input array
		        
		        //
		        
		        //{1,7,4,5,0,0,0,0}

		        moveZerosToEnd(arr);

		        // Printing the modified array
		        System.out.println(Arrays.toString(arr));
		    }

		    public static void moveZerosToEnd(int[] arr) {
		    	 int nonZeroIndex = 0; // This will track where to place the non-zero numbers

		         // Step 1: Move all non-zero numbers forward
		         for (int i = 0; i < arr.length; i++) {
		             if (arr[i] != 0) {//arr[0]!=0 //7!=0
		                 arr[nonZeroIndex] = arr[i]; // Place non-zero number in its correct position
		                 nonZeroIndex++; // Move the index forward
		             }
		         }
		         
		         //{1,7,4,5,0,0,0,0}
		         for (int i = nonZeroIndex; i < arr.length; i++) {
		             arr[i] = 0;
		         }
		    }
		

	}


