package ArraysCode;

public class OddNumbersAtStarting {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 5, 5, 6};
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // If left is odd, move on
            if (arr[left] % 2 == 0) {
                left++;
            }
            // If right is even, move on
            else if (arr[right] % 2 == 1) {
                right--;
            }
            // If left is even and right is odd, swap
            else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        // Print result
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
