package May11;
public class NumberIsPalindromeOrNot {
    public static void main(String[] args) {
        int num = 121;
        int result = 0;
        int temp = num;
        while (num > 0) {
            int digit = num % 10; // Get the last digit
            result = (result * 10) + digit; // Reverse the number
            num = num / 10; // Remove the last digit
        }

        if (temp == result) {
            System.out.println("The number is a palindrome.");
        } else {
            System.out.println("The number is not a palindrome.");
        }
    }
}
