package StringCodingQuestions;

import java.util.Arrays;

public class greaterthanTarget {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Given an array and a target element, find the element that is the least in the array but greater than the target.
		
		int arr[] = { 1, 4, 5, 6, 7, 3, 9, 10, 2, 8 };
		
		// 1, 2, 3, 4, 5, 6, 7, 8, 9 , 10;		
		int target =8;
		
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]==target) {
				
				System.out.println(arr[i]+1);
			}
			
			
		}
		
	}

}
