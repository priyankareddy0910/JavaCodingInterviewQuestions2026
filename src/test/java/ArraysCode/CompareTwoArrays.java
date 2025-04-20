package ArraysCode;

public class CompareTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int []  a1= {1,2,3,4,5};
		
		int []  a2= {1,2,3,4,5};
		
		
		boolean flag = true;
		
		if(a1.length==a2.length) {
			
			for(int i=0;i<a1.length-1;i++) {
				
				if(a1[i]!=a2[i]) {
					
					flag = false;
				
					
				}
				
				
			}
			
			
		}else {
			
			flag=false;
		}
		
		
		
		if(flag==false) {
			
			System.out.println("they are requal");
			
			
		}else {
			
			System.out.println("they are not requal");
			
		}
		
	
}

	
}


//if (Arrays.equals(arr1, arr2))
//System.out.println("Same");
//else
//System.out.println("Not same");
//}
//}