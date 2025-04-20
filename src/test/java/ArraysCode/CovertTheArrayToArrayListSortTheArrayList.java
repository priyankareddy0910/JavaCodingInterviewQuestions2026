package ArraysCode;

import java.util.ArrayList;
import java.util.List;

public class CovertTheArrayToArrayListSortTheArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int [] a= {1,2,8,9,3};
		
		List<Integer> list  = new ArrayList();
		
		
		
		for(int k:a) {
			
			list.add(k);
			
			
		}
		
		for(int i=0;i<list.size()-1;i++) {
			
				for (int j = 0; j < list.size() - 1; j++) {
				
				if(list.get(j)>list.get(j+1)) {     
					
					
					
					 
					
					
					int temp =list.get(j);
					
					list.set(j, list.get(j+1));
					
					list.set(j+1, temp);
					
					
				}
				
				
			}
			
			
		}
		
		int LargestNumber = list.get(list.size()-1);
		
		System.out.println("Largest number: " + LargestNumber);
		
		System.out.println("Largest number is: " + list);
		
	}
	

		

	}


