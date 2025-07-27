package ArraysCode;

public class CountPairsWithGivenSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a [] = {1,5,7,-1,5};
		
		int sum=6, count =0;
		
		for(int i=0;i<a.length;i++) {
			
			for(int j=i+1;j<a.length;j++) {
				
				if(a[i]+a[j]==sum) {
					
					count++;
					 System.out.println("Pair found at indices: " + i + " and " + j);
					System.out.println("Pair found: " + a[i] + ", " + a[j]);
					
					
				}
				
				
				
			}
			
			
		}
		
		System.out.println(count);
		
	}
	
}
		
		
		
		



