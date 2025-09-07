package ArraysCode;

public class LargestNumberintheArray {
	
	public static void main(String[] args) {
	

int [] a={4,3,3,1,2,7};

//1,3,6,7

//Largest number in the array 7 
	 int smallest= a[0]; //a[0]=1
	 
	 int Largest= a[0]; 
	 
	 for(int i=1;i<a.length;i++) {  // i =1,2,3,4,5
		 
		 if(a[i]<smallest) { //3 > 1

			 smallest=a[i];
		 
		 
	 } else if(a[i]>Largest) {
		 
		 
		 Largest=a[i];
		 
	 }	
		
	}
	 
	 System.out.println(smallest);
	 
	 System.out.println(Largest);

}
	
}