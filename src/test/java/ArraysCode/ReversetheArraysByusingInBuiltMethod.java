package ArraysCode;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReversetheArraysByusingInBuiltMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Integer [] a = {1,4,5,8,1};
		
		
		List<Integer> list = Arrays.asList(a);
		
		Collections.reverse(list);
		
		System.out.println(list);
		
		
		a= list.toArray(new Integer[0]);
		
		
		System.out.println("oy" +Arrays.toString(a));
		

	}

}
