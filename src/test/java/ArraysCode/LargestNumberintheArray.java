package ArraysCode;

public class LargestNumberintheArray {
	
	public static void main(String[] args) {
	

int [] a={1,3,5,6,6,7};


//1,3,6,7


	 int smallest=a[0];
	 int Largest= a[0];
	 
	
	 
	 for(int i=1;i<a.length;i++) {  // 1<4  2<4 3<4 ;  
		 
		 if(a[i]<smallest) {
			 
			 smallest=a[i];
			 
			 
		 }else if (a[i]>Largest) {
			 
			 Largest=a[i];
		 }

			 
		 
	 }
	 
	 
	 System.out.println(smallest);
	 System.out.println(Largest);
	 
	 
		
		
	}

}