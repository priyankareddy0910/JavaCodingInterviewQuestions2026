package ArraysCode;

public class Findmaximumdifferencewithinputarray {

	 public static void main(String[] args) {
	        int[] array = {23, 67, 1, 6, 97, 21, 7};
	        int maxDifference = findMaxDifference(array);
	        System.out.println("Maximum difference: " + maxDifference);
	    }

	    public static int findMaxDifference(int[] array) {
	        // Initialize min and max with the first element of the array
	        int min = array[0];
	        int max = array[0];

	        // Loop through the array to find the minimum and maximum values
	        for (int i = 1; i < array.length; i++) {
	            if (array[i] < min) {
	                min = array[i]; // Update min if current element is smaller
	            }
	            if (array[i] > max) {
	                max = array[i]; // Update max if current element is larger
	            }
	        }

	        // Calculate and return the maximum difference
	        return max - min;
	    }
	}