package ArraysCode;

public class MergeTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int [] a= {1,2,3};
		
		int b[]= {4,5,6};
		
		int[] combine=new int [a.length+b.length];
		
		for(int i=0;i<a.length;i++) {
			
			combine[i]=a[i];
			
		}
		
     for(int i=0;i<b.length;i++) {
			
			combine[a.length+i]=b[i];
			
		}
				
				
		for(int k:combine) {
			
			System.out.println(k);
			
		}
		

	}

}
