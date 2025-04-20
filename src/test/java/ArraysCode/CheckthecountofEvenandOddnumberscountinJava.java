package ArraysCode;

public class CheckthecountofEvenandOddnumberscountinJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int[] numbers = {10, 25, 30, 47, 50, 65, 80, 99}; // Sample array

		        int evenCount = 0, oddCount = 0;

		        for (int num : numbers) {
		            if (num % 2 == 0) {
		                evenCount++;
		            } else {
		                oddCount++;
		            }
		        }

		        System.out.println("Even numbers count: " + evenCount);
		        System.out.println("Odd numbers count: " + oddCount);
		    }
		

	}


