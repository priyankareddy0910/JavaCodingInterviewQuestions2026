package ArraysCode;

import java.util.Arrays;
import java.util.Collections;

public class DescendingOrderArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Integer [] a = {4,8,9};
		
		Arrays.sort(a,Collections.reverseOrder());
		
		System.out.println(Arrays.toString(a));

	}

}
